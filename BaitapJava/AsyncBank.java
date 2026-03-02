import java.util.concurrent.CompletableFuture;

public class AsyncBank {

    public static void main(String[] args) {
        System.out.println("=== HỆ THỐNG GIAO DỊCH BẤT ĐỒNG BỘ ===\n");

        double amountToTransfer = 500.0; 

        CompletableFuture.supplyAsync(() -> {
            
            System.out.println("[1] Đang xác thực thông tin khách hàng...");
            sleep(1000);
            boolean isAuthSuccess = true; 
            
            if (!isAuthSuccess) {
                throw new RuntimeException("Xác thực thông tin thất bại!");
            }
            System.out.println("-> Xác thực thành công.");
            return "USER_999";
            
        }).thenApplyAsync(userId -> {
            
            System.out.println("[2] Đang kiểm tra số dư cho tài khoản " + userId + "...");
            sleep(1500); 
            double accountBalance = 1000.0; 
            
            if (accountBalance < amountToTransfer) {
                throw new RuntimeException("Số dư không đủ để thực hiện giao dịch.");
            }
            System.out.println("-> Số dư hợp lệ ($" + accountBalance + ").");
            return amountToTransfer;
            
        }).thenAcceptAsync(amount -> {
           
            System.out.println("[3] Đang thực hiện chuyển khoản $" + amount + "...");
            sleep(2000); 
            System.out.println("=> GIAO DỊCH THÀNH CÔNG!");
            
        }).exceptionally(ex -> {
           
            System.err.println("=> GIAO DỊCH BỊ HUỶ BỎ: " + ex.getCause().getMessage());
            return null;
            
        }).join();
    }

    private static void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}