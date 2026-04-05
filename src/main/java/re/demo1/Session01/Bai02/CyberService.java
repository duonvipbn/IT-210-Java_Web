package re.demo1.Session01.Bai02;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

@Service
public class CyberService {

    @Autowired
    private ApplicationContext context;

    public void startNewSession(String machineId, double initialTime) {
        // Lay mot bean Prototype moi tu Context
        PlaySession session = context.getBean(PlaySession.class);
        session.setMachineId(machineId);
        session.addTime(initialTime);
    }
}