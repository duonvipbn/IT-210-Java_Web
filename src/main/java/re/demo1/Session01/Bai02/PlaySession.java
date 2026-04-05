package re.demo1.Session01.Bai02;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype") // Quan trọng: Tạo đối tượng mới mỗi khi được gọi
public class PlaySession {
    private String machineId;
    private double playTime = 0;

    public void setMachineId(String machineId) {
        this.machineId = machineId;
    }

    public void addTime(double time) {
        this.playTime += time;
        System.out.println("May " + machineId + " da tang them " + time + " phut. Tong: " + playTime);
    }

    public double getPlayTime() {
        return playTime;
    }
}