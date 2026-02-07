    package com.sakib;

    import android.content.Context;
    import android.net.ConnectivityManager;
    import android.net.Network;
    import android.net.NetworkCapabilities;
    import android.os.Build;
    import android.text.TextUtils;

    import java.net.NetworkInterface;
    import java.util.Enumeration;

    import javax.net.ssl.HttpsURLConnection;
    import javax.net.ssl.SSLContext;
    import javax.net.ssl.TrustManagerFactory;
    import java.security.KeyStore;
    import java.security.cert.CertificateFactory;
    import java.io.InputStream;

    public class SecurityProtections {

        /** Detect if VPN is active */
        public static boolean isVpnActive(Context context) {
            try {
                ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
                if (cm == null) return false;

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    Network[] networks = cm.getAllNetworks();
                    for (Network network : networks) {
                        NetworkCapabilities caps = cm.getNetworkCapabilities(network);
                        if (caps != null && caps.hasTransport(NetworkCapabilities.TRANSPORT_VPN)) {
                            return true;
                        }
                    }
                }

                Enumeration<NetworkInterface> nis = NetworkInterface.getNetworkInterfaces();
                while (nis.hasMoreElements()) {
                    NetworkInterface intf = nis.nextElement();
                    if (intf != null && intf.isUp()) {
                        String name = intf.getName();
                        if (name != null && (name.startsWith("tun") || name.startsWith("ppp") || name.startsWith("pptp") || name.startsWith("wg"))) {
                            return true;
                        }
                    }
                }
            } catch (Exception ignored) {}
            return false;
        }

        /** Detect if device is using proxy */
        public static boolean isUsingProxy() {
            String host = System.getProperty("http.proxyHost");
            String port = System.getProperty("http.proxyPort");

            return (!TextUtils.isEmpty(host) && !TextUtils.isEmpty(port));
        }

        /** Example: Certificate pinning (prevents HttpCanary MITM) */
        public static void enableCertificatePinning(Context context, int rawCertResId) {
            try {
                CertificateFactory cf = CertificateFactory.getInstance("X.509");
                InputStream caInput = context.getResources().openRawResource(rawCertResId);
                java.security.cert.Certificate ca = cf.generateCertificate(caInput);
                caInput.close();

                KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
                keyStore.load(null, null);
                keyStore.setCertificateEntry("ca", ca);

                TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                tmf.init(keyStore);

                SSLContext sslContext = SSLContext.getInstance("TLS");
                sslContext.init(null, tmf.getTrustManagers(), null);

                HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
