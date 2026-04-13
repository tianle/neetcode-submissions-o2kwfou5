class DynamicArray {
    int [] data;
    int capacity = 0;
    int size = 0;
    int curIdx = 0;
    public DynamicArray(int capacity) {
        data = new int[capacity];
        this.capacity = capacity;
        size = 0;
    }

    public int get(int i) {
        return data[i];
    }

    public void set(int i, int n) {
        data[i] = n;

    }

    public void pushback(int n) {
        if (this.size == this.capacity){
            resize();
        }
        set (this.size, n);
        this.size++;
    }

    public int popback() {
            size --;
            return data[size];


    }

    private void resize() {
        int newSize = capacity *2;
        int [] newData = new int[newSize];
        for (int i =0; i< data.length; i++){
            newData[i] = data[i];
        }
        this.data = newData;
        this.capacity = newSize;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return this.capacity;
    }
}
