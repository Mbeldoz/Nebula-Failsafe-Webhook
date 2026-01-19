package com.example.nebula;

import net.minecraft.client.Minecraft;
import net.minecraft.util.StringUtils;

import java.io.File;
import java.io.RandomAccessFile;

//idk which one better. read logs or chat.
//if this cause lag/mem leak lmk. ill change to hook chat instead
public class LogFileTailer {

    private static final String TRIGGER = "Failsafe triggered";
    private static volatile boolean running = false;

    //delay
    private static String lastClean = "";
    private static long lastMs = 0L;

    public static void start() {
        if (running) return;
        running = true;

        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {
                tailLoop();
            }
        }, "Nebula-LogTailer");

        t.setDaemon(true);
        t.start();

        System.out.println("[Mbeldoz] Log tailer started. TRIGGER=" + TRIGGER);
    }

    private static void tailLoop() {
        RandomAccessFile raf = null;
        try {
            File mcDir = Minecraft.getMinecraft().mcDataDir;
            File logFile = new File(new File(mcDir, "logs"), "latest.log");

            //Hardcoded typeshi
            while (running && !logFile.exists()) {
                sleep(500);
            }
            if (!running) return;

            raf = new RandomAccessFile(logFile, "r");

            long pointer = raf.length();
            raf.seek(pointer);

            while (running) {
                String line = raf.readLine();
                if (line == null) {
                    long len = raf.length();
                    if (len < pointer) {
                        try { raf.close(); } catch (Exception ignored) {}
                        raf = new RandomAccessFile(logFile, "r");
                        pointer = 0;
                        raf.seek(pointer);
                    }
                    sleep(80);
                    continue;
                }

                pointer = raf.getFilePointer();

                // Debug Thingy, dont delete
                // System.out.println("[Mbeldoz][DBG] " + line);

                handleLine(line);
            }
        } catch (Throwable t) {
            t.printStackTrace();
        } finally {
            if (raf != null) try { raf.close(); } catch (Exception ignored) {}
        }
    }

    private static void handleLine(String line) {
        if (line == null) return;

        if (line.indexOf("[CHAT]") == -1) return;

        String clean = line.replace("Â", "");
        clean = StringUtils.stripControlCodes(clean).trim();
        if (clean.length() == 0) return;

        String lower = clean.toLowerCase();
        if (lower.indexOf(TRIGGER.toLowerCase()) == -1) return;

        long now = System.currentTimeMillis();
        if (clean.equals(lastClean) && (now - lastMs) < 2000L) return;
        lastClean = clean;
        lastMs = now;

        String bl = (MbeldozConfig.blacklist == null) ? "" : MbeldozConfig.blacklist.trim();
        if (bl.length() > 0) {
            String[] list = bl.split("\\|");
            for (int i = 0; i < list.length; i++) {
                String bad = list[i];
                if (bad == null) continue;
                bad = bad.trim();
                if (bad.length() == 0) continue;
                if (lower.indexOf(bad.toLowerCase()) != -1) return;
            }
        }

        String url = (MbeldozConfig.webhookUrl == null) ? "" : MbeldozConfig.webhookUrl.trim();
        if (url.length() == 0) return;

        // Debug Thingy, dont delete
        //System.out.println("[Mbeldoz] MATCHED: " + clean);

        String payload = "@everyone Trigger Detected\n```" + clean + "```";
        DiscordWebhookSender.sendAsync(url, payload);
    }

    private static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }
}
