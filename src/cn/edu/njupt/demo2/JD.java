package cn.edu.njupt.demo2;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@AllArgsConstructor
public class JD implements Switch{
    private String name;
    private boolean isOn;

    @Override
    public void press() {
        // 控制设备开关
        isOn = !isOn;
    }

}
