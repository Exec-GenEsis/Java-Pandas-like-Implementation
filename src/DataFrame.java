import java.util.Arrays;

public class DataFrame {
    private HashTable<SeriesV2<Object>> tabularData;
    private int numRows;
    private int numCols;

    public DataFrame() {
        tabularData = new HashTable<>();
        numRows = 0;
        numCols = 0;
    }

    public DataFrame(String _k, SeriesV2<Object> _series) {
        if (_k == null) {
            throw new NullPointerException("DataFrame(String _k, SeriesV2<Object> _series): _k is null");
        }
        if (_series == null) {
            throw new NullPointerException("DataFrame(String _k, SeriesV2<Object> _series): _series is null");
        }

        tabularData = new HashTable<>();
        numCols = 1;
        numRows = _series.getLength();
        tabularData.insert(_k, _series);
    }

    public SeriesV2<Object> colLoc(String k) {
        if (k == null) {
            throw new NullPointerException("colLoc(String k): k is null");
        }
        return tabularData.lookup(k);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("printing the dataframe ...\n==================\n");
        String[] toPrint = tabularData.getValidKeys();

        for (int i = 0; i < toPrint.length; i++) {
            sb.append("[colName:\t").append(toPrint[i]).append("]\n");
            sb.append(tabularData.lookup(toPrint[i]));
            sb.append("\n");
        }

        return sb.toString();
    }

    public int getNumRows() {
        return numRows;
    }

    public int getNumCols() {
        return numCols;
    }

    public String[] getColNames() {
        return tabularData.getValidKeys();
    }

    private void validateSeriesCompatibility(SeriesV2<Object> s) {
        if (numCols == 0) {
            return;
        }

        String[] existingNames = tabularData.lookup(getColNames()[0]).getRowNames();
        String[] newNames = s.getRowNames();

        if (existingNames.length != newNames.length || !Arrays.equals(existingNames, newNames)) {
            throw new IllegalArgumentException(
                    "addColumn(String k, SeriesV2<Object> s): row names do not match the dataframe"
            );
        }
    }

    public void addColumn(String k, SeriesV2<Object> s) {
        if (k == null) {
            throw new NullPointerException("addColumn(String k, SeriesV2<Object> s): k is null");
        }
        if (s == null) {
            throw new NullPointerException("addColumn(String k, SeriesV2<Object> s): s is null");
        }

        if (numCols == 0) {
            numRows = s.getLength();
        } else {
            if (s.getLength() != numRows) {
                throw new IllegalArgumentException(
                        "addColumn(String k, SeriesV2<Object> s): the length of s does not match dataframe row count"
                );
            }
            validateSeriesCompatibility(s);
        }

        boolean alreadyExists = tabularData.lookup(k) != null;
        tabularData.insert(k, s);

        if (!alreadyExists) {
            numCols++;
        }
    }

    public void removeColumn(String k) {
        if (k == null) {
            throw new NullPointerException("removeColumn(String k): k is null");
        }

        if (tabularData.lookup(k) == null) {
            throw new IllegalArgumentException("removeColumn(String k): column does not exist");
        }

        tabularData.delete(k);
        numCols--;

        if (numCols == 0) {
            numRows = 0;
        }
    }
}