public class AndroidBridge {
        @JavascriptInterface
        public void requestAudioPermission() {
            runOnUiThread(() -> ensureMediaPermissions());
        }

        @JavascriptInterface
        public void setTorch(boolean enabled) {
            runOnUiThread(() -> setTorchInternal(enabled));
        }

        @JavascriptInterface
        public void vibrateNoMatch() {
            runOnUiThread(() -> {
                long[] pattern = new long[]{0, 180, 70, 220, 70, 260};
                try {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                        VibratorManager manager = (VibratorManager) getSystemService(Context.VIBRATOR_MANAGER_SERVICE);
                        if (manager != null) {
                            Vibrator vibrator = manager.getDefaultVibrator();
                            vibrator.vibrate(VibrationEffect.createWaveform(pattern, -1));
                        }
                    } else {
                        @SuppressWarnings("DEPRECATION")
                        Vibrator vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
                        if (vibrator != null) {
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                vibrator.vibrate(VibrationEffect.createWaveform(pattern, -1));
                            } else {
                                @SuppressWarnings("DEPRECATION")
                                long[] legacyPattern = pattern;
                                vibrator.vibrate(legacyPattern, -1);
                            }
                        }
                    }
                } catch (Exception ignored) {
                }
            });
        }
    }
