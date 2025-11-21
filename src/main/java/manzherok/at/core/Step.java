package manzherok.at.core;

import manzherok.at.core.exception.TestException;

import java.sql.SQLException;

@FunctionalInterface
public interface Step {
    void exec() throws InterruptedException, SQLException, TestException;
}
