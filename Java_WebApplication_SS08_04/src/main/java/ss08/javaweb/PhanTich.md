Input/Output

Input : password, confirmPassword
Output:
- password giong confirmPassword => true
- khac nhau => false
- khac null

2 Giai phap
Dung if else trong controller
if (dto.getPassword() == null || dto.getConfirmPassword() == null ||
!dto.getPassword().equals(dto.getConfirmPassword())) {
model.addAttribute("error", "Password không khớp");
}
Nhược điểm
Vi phạm Clean Code
Không tái sử dụng
Controller bị “phình to”

Customer Validation
Tao @PasswordMatches gan len class DTO


So sanh
| Tiêu chí               | if-else   | Custom Annotation |
| ---------------------- | --------- | ----------------- |
| Boilerplate            | ❌ nhiều   | ✅ ít              |
| Tái sử dụng            | ❌ không   | ✅ có              |
| Clean Code             | ❌ vi phạm | ✅ đúng            |
| Separation of Concerns | ❌         | ✅                 |
| Dễ bảo trì             | ❌         | ✅                 |