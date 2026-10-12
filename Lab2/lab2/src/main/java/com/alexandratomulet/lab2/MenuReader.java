package com.alexandratomulet.lab2;

import java.io.IOException;
import java.util.List;

public interface MenuReader {
    List<String> readMenu() throws IOException;
}
