package api.dto.order;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// Из за бага этот DTO оказался не у дел, но я решил оставить, т.к. вообще-то по документации он нужен для работы тестов.
// DTO на ответы по факту оказались не нужны, всё удалил.

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderCancelRequest {
    private Integer track;
}