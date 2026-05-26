package com.tngtech.jgiven.report.model;

import java.util.ArrayList;
import java.util.List;
import com.google.common.collect.Lists;
import com.tngtech.jgiven.annotation.Table.HeaderType;
import com.tngtech.jgiven.impl.util.AssertionUtil;

/**
 * Represents a data table argument.
 */
public class DataTable {

    /**
     * The type of the header
     */
    private HeaderType headerType;

    /**
     * The data of the table as a list of rows
     */
    private List<List<String>> data;

    public DataTable(HeaderType headerType, List<List<String>> data) {
        this.headerType = headerType;
        this.data = copy(data);
    }

    private List<List<String>> copy(List<List<String>> data) {
        List<List<String>> dataCopy = Lists.newArrayListWithExpectedSize(data.size());
        for (List<String> row : data) {
            dataCopy.add(new ArrayList<String>(row));
        }
        return dataCopy;
    }

    public HeaderType getHeaderType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHeaderType(HeaderType headerType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<List<String>> getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setData(List<List<String>> data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRowCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasHorizontalHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasVerticalHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addColumn(int i, List<String> column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getColumnCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addRow(int i, List<String> row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
