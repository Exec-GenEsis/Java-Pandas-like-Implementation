public class SeriesV2<T> implements Series<T> {
    private LL<T> seriesData;
    private BST<String, T> seriesDataBST;

    public SeriesV2(String[] _rowNames, T[] _data) {
        if (_data == null) {
            throw new NullPointerException("Series(String[] _index, T[] _data): _data can't be null");
        }

        this.seriesData = new LL<>();
        this.seriesDataBST = new BST<>();

        if (_rowNames == null) {
            _rowNames = new String[_data.length];
            for (int i = 0; i < _data.length; i++) {
                _rowNames[i] = String.valueOf(i);
            }
        } else if (_rowNames.length != _data.length) {
            throw new IllegalArgumentException(
                    "Series(String[] _index, T[] _data): the length of _index and _data must be the same"
            );
        }

        for (int i = 0; i < _rowNames.length; i++) {
            if (_rowNames[i] == null || _rowNames[i].isBlank()) {
                throw new IllegalArgumentException(
                        "Series(String[] _index, T[] _data): _rowNames is not valid"
                );
            }
            for (int j = 0; j < i; j++) {
                if (_rowNames[i].equals(_rowNames[j])) {
                    throw new IllegalArgumentException(
                            "Series(String[] _index, T[] _data): duplicate row name " + _rowNames[i]
                    );
                }
            }
        }

        for (int i = 0; i < _data.length; i++) {
            seriesData.appendNode(_rowNames[i], _data[i]);
            seriesDataBST.addNode(_rowNames[i], _data[i]);
        }
    }

    public String toString() {
        return String.valueOf(seriesData);
    }

    public int getLength() {
        return seriesData.getLength();
    }

    public String[] getRowNames() {
        return seriesData.getIndexArray();
    }

    public String[] getData() {
        return seriesData.getDataArray();
    }

    public void append(String rn, T d) {
        if (rn == null || rn.isBlank()) {
            rn = String.valueOf(seriesDataBST.getSize());
        }

        if (seriesDataBST.searchNode(rn) != null) {
            throw new IllegalArgumentException("append(String rn, T d): duplicate row name");
        }

        seriesData.appendNode(rn, d);
        seriesDataBST.addNode(rn, d);
    }

    public T loc(String rn) {
        if (rn == null) {
            throw new NullPointerException("loc(String rn): rn can't be null");
        }
        if (rn.isBlank()) {
            throw new IllegalArgumentException("loc(String rn): rn can't be an empty string");
        }

        BST<String, T>.BSTNode returnData = seriesDataBST.searchNode(rn);
        return (returnData == null) ? null : returnData.getData();
    }

    public T[] loc(String[] rn) {
        if (rn == null) {
            throw new NullPointerException("loc(String[] rn): rn[] can't be null");
        }
        if (rn.length == 0) {
            throw new IllegalArgumentException("loc(String[] rn): rn[] can't be an empty array");
        }

        T[] results = (T[]) new Object[rn.length];
        for (int i = 0; i < rn.length; i++) {
            results[i] = loc(rn[i]);
        }
        return results;
    }

    public T iloc(int ind) {
        try {
            String mustFind = seriesData.getIndexArray()[ind];
            return loc(mustFind);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("the index " + ind + " is not valid... returning null");
            return null;
        }
    }

    public boolean drop(String rn) {
        if (rn == null) {
            throw new NullPointerException("drop(String rn): rn can't be null");
        }
        if (rn.isBlank()) {
            throw new IllegalArgumentException("drop(String rn): rn can't be an empty String");
        }

        if (seriesDataBST.searchNode(rn) == null) {
            return false;
        }

        seriesData.removeNode(rn);
        seriesDataBST.removeNode(rn);
        return true;
    }

    public void fillNull(T value) {
        if (value == null) {
            throw new IllegalArgumentException("fillNull(T value): value can't be null");
        }

        String[] rowNames = seriesData.getIndexArray();
        for (int i = 0; i < seriesData.getLength(); i++) {
            BST<String, T>.BSTNode node = seriesDataBST.searchNode(rowNames[i]);
            if (node != null && node.getData() == null) {
                seriesData.updateNode(rowNames[i], value);
                seriesDataBST.updateNode(rowNames[i], value);
            }
        }
    }
}