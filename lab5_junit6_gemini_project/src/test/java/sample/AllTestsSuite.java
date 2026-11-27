package sample;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({VectorsTest.class, UtilsTest.class})
public class AllTestsSuite {
}
