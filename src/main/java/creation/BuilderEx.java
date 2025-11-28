package creation;

import java.util.HashMap;
import java.util.Map;

public class BuilderEx {

    public static void main(String[] args) {
        HttpRequest request = HttpRequest.builder()
                .url("www.some.com/v1/resource/3")
                .method("GET")
                .timeout(10_000)
                .build();
    }

    static class HttpRequest {
        private String url;
        private String method;
        private String body;
        private Map<String, String> headers;
        private int timeout;

        public HttpRequest(String url, String method, String body, Map<String, String> headers, int timeout) {
            this.url = url;
            this.method = method;
            this.body = body;
            this.headers = headers;
            this.timeout = timeout;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static class Builder {
            private String url;
            private String method = "GET";
            private String body = "";
            private Map<String, String> headers = new HashMap<>();
            private int timeout = 5000;

            private Builder() {}

            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public Builder method(String method) {
                this.method = method;
                return this;
            }

            public Builder body(String body) {
                this.body = body;
                return this;
            }

            public Builder headers(Map<String, String> headers) {
                this.headers = headers;
                return this;
            }

            public Builder timeout(int timeout) {
                this.timeout = timeout;
                return this;
            }

            public HttpRequest build() {
                this.validate();
                return new HttpRequest(url, method, body, headers, timeout);
            }

            private void validate() {
                /// perform some validation
            }
        }

    }

}
