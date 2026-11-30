
class Cashier {
    int n, discount;
    int[] prices;
    int cnt = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.prices = new int[2001];

        for (int i = 0; i < products.length; i++) {
            this.prices[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        cnt++;

        int tot = 0;

        for (int i = 0; i < product.length; i++) {
            tot += prices[product[i]] * amount[i];
        }

        if (cnt == n) {
            cnt = 0;
            return tot * (100.0 - discount) / 100.0;
        }

        return tot;
    }
}
