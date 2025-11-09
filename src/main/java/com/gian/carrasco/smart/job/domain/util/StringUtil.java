package com.gian.carrasco.smart.job.domain.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class StringUtil {
 public static boolean hasData(String s) {
  return s != null && !s.isBlank();
 }
}
