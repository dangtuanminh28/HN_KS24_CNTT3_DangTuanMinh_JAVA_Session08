package MiniTest;

public class StudentManager {
    // Khai báo mảng có kích thước tối đa là 100
    private Student[] list = new Student[100];
    private int count = 0; // Biến theo dõi số lượng SV hiện tại

    // [FR1] THÊM SINH VIÊN
    public boolean addStudent(Student s) {
        if (count >= list.length) {
            System.out.println("Lỗi: Danh sách đã đầy!");
            return false;
        }
        // Kiểm tra trùng mã
        for (int i = 0; i < count; i++) {
            if (list[i].getId().equalsIgnoreCase(s.getId())) {
                return false;
            }
        }
        list[count] = s; // Thêm vào vị trí trống tiếp theo
        count++;
        return true;
    }

    // [FR2] HIỂN THỊ (Duyệt mảng đến vị trí count)
    public void showAll() {
        if (count == 0) {
            System.out.println("Danh sách trống!");
            return;
        }
        for (int i = 0; i < count; i++) {
            list[i].displayRow();
        }
    }

    // [FR5] XÓA SINH VIÊN (Dịch chuyển phần tử)
    public void deleteById(String id) {
        int indexFound = -1;
        for (int i = 0; i < count; i++) {
            if (list[i].getId().toLowerCase().equals(id.toLowerCase())) {
                indexFound = i;
                break;
            }
        }

        if (indexFound != -1) {
            // Dịch chuyển các phần tử phía sau lên phía trước
            for (int i = indexFound; i < count - 1; i++) {
                list[i] = list[i + 1];
            }
            list[count - 1] = null; // Xóa tham chiếu cuối cùng
            count--;
            System.out.println("Xóa thành công!");
        } else {
            System.out.println("Không tìm thấy mã SV để xóa!");
        }
    }

    public Student findById(String id) {
        for (int i = 0; i < count; i++) {
            if (list[i].getId().equals(id)) {
                return list[i];
            }
        }
        return null;
    }

    public void updateStudent(String id, String newName, int newAge) {
        Student s = findById(id); // Gọi hàm tìm kiếm ở trên
        if (s != null) {
            s.setName(newName);
            s.setAge(newAge);
            System.out.println("Cập nhật thành công!");
        } else {
            System.out.println("Không tìm thấy mã SV này!");
        }
    }

    public void sortByAvgScore() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (list[j].getAvgScore() < list[j + 1].getAvgScore()) {
                    // Hoán vị (Swap)
                    Student temp = list[j];
                    list[j] = list[j + 1];
                    list[j + 1] = temp;
                }
            }
        }
    }
}