/*
 * Copyright 2025 the original author or authors.
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * https://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.moderne.jsonrpc;

import lombok.Getter;

@Getter
public class JsonRpcException extends Throwable {
    private final JsonRpcError error;

    public JsonRpcException(JsonRpcError error) {
        super(formatMessage(error));
        this.error = error;
    }

    private static String formatMessage(JsonRpcError error) {
        StringBuilder sb = new StringBuilder();
        sb.append("{code=").append(error.getError().getCode())
                .append(", message='").append(error.getError().getMessage()).append("'}");
        if (error.getError().getData() != null) {
            sb.append("\nRemote traceback:\n").append(error.getError().getData());
        }
        return sb.toString();
    }
}
