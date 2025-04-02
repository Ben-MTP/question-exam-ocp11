Interface
	abstract method
	static method
		private -> chỉ có ảnh hưởng trong phạm vi của Interface đó mà thôi
		default -> không có phạm vi truy cập thì mặc định nó sẽ là public
		protected
			Bản thân Interface sẽ không có Subclass, mà chỉ có các implement (việc triển khai) Nên việc sử dụng protected sẽ không mang lại ý nghĩa trong trường hợp này.
		public -> có thể gọi trực tiếp trong qua Tên Interface
	default method -> Nó mong muốn triển khai một Method trong Interface mà không phải mô tả triển khai tại các implement trước đó của nó.
		Ví dụ: 1 Interface được triển khai trong 10-15 implement khác, nếu thêm một method vào Interface này, đồng nghĩa sửa 10-15 class kia thì không đúng lắm -> lúc này default method được sử dụng để nâng cao tính hiệu quả khi triển khai.
		Các class nếu muốn triển khai theo cách riêng thì có thể override lại nếu cần.
		
	private method
		Lúc này sẽ chỉ có phạm vi bên trong Interface được phép gọi (static method, default method)
		Tương đương như private static method

