package com.example.orderserver;

import java.time.Instant;

public record ApiResponseError(Instant timestamp, int status, String error, String path){
}
