package wrappers;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Proxy {

    public static void main(String[] args) {
        ProxyInternet proxyInternet = new ProxyInternet(new RegularInternet(),
                Set.of("www.google.com", "www.edx.com"));

        proxyInternet.connect("www.edx.com");
        proxyInternet.connect("www.fb.com");
    }

    interface Internet {
        void connect(String url);
    }

    static class RegularInternet implements Internet {
        @Override
        public void connect(String url) {
            System.out.println("Connecting to " + url);
        }
    }

    static class ProxyInternet implements Internet {
        private RegularInternet internet;
        private Set<String> blockedURLs;

        public ProxyInternet(RegularInternet internet) {
            this.internet = internet;
            this.blockedURLs = new HashSet<>();
        }

        public ProxyInternet(RegularInternet internet, Set<String> blockedURLs) {
            this.internet = internet;
            this.blockedURLs = blockedURLs;
        }

        public boolean addBlockedURL(String url) {
            return blockedURLs.add(url);
        }

        @Override
        public void connect(String url) {
            if (blockedURLs.contains(url)) System.out.println("Website Blocked");
            else internet.connect(url);
        }
    }
}
