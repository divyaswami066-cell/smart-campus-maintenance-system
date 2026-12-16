package com.campus.maintenance.dto;
import java.util.List;
public record ApiError(String error,List<String> details) { public ApiError(String error){this(error,List.of());} }
