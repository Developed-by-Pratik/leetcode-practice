class Solution {
    public int[] productExceptSelf(int[] numbers) {
        int length = numbers.length;
        int[] products = new int[length];

        //left products
        int[] leftArr = new int[length];
        leftArr[0] = 1;
        for (int j = 1; j < length; j++) {
            leftArr[j] = leftArr[j-1] * numbers[j-1];
        }

        //right products
        int[] rightArr = new int[length];
        rightArr[length-1] = 1;
        for (int j = length-2; j >= 0; j--) {
            rightArr[j] = rightArr[j+1] * numbers[j+1];
        }

        for (int i = 0; i < length; i++) {
            products[i] = leftArr[i] * rightArr[i];
        }


        return products;
    }
}