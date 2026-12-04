// SPDX-License-Identifier: AGPL-3.0-or-later
package javolution;
import _templates.javolution.testing.TestContext;
/**
 * Standalone regression runner used only by the explicit test-all target.
 */
public final class AllTestRunner {
	private AllTestRunner() {}
	public static void main(String[] args) throws Exception {
		TestContext.enter(TestContext.REGRESSION);
		try {
			TestContext.run(new AllTestSuite());
		}
		finally {
			TestContext.exit();
		}
	}
}