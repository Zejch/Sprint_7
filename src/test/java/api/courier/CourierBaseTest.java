package api.courier;

import api.settings.BaseTest;
import org.junit.After;

public class CourierBaseTest extends BaseTest {

    protected CourierSteps courierSteps = new CourierSteps();
    protected int createdCourierId;

    @After
    public void cleanUpCourier() {
        if (createdCourierId > 0) {
            courierSteps.deleteCourierAndSuccessCheck(createdCourierId);
        }
    }
}