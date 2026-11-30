package com.example.paymentreconciliation.reconciliation.rule;

import java.util.Optional;

public interface MatchingRule {

	Optional<MatchOutcome> evaluate(MatchContext context);

	int order();

}
