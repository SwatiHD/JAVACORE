package dinjection;

public class ProductInformation {
		private String ProductId;
		private String productName;
		private int Price;
		private boolean isExpired;
		public String getProductId() {
			return ProductId;
		}
		public void setProductId(String productId) {
			System.out.println("Product Id is called with "+ productId);
			this.ProductId = productId;
		}
		public String getProductName() {
			return productName;
		}
		public void setProductName(String productName) {
			System.out.println("Product Name is called with "+ productName);
			this.productName = productName;
		}
		public int getPrice() {
			return Price;
		}
		public void setPrice(int price) {
			System.out.println("Product Price is called with "+ price);
			this.Price = price;
		}
		public boolean getIsExpired() {
			return isExpired;
		}
		public void setIsExpired(boolean isExpired) {
			System.out.println("Product expired is called with "+ isExpired);
			this.isExpired = isExpired;
		}
		@Override
		public String toString() {
			return "ProductInformation [ProductId=" + ProductId + ", productName=" + productName + ", Price=" + Price
					+ ", isExpired=" + isExpired + "]";
		}
		
		
}
