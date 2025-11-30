package com.moneyfarm.sections.thematics.fragments.recap;

import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.NavDirections;
import com.moneyfarm.R;

/* loaded from: classes11.dex */
public class ThematicsRecapFragmentDirections {
    private ThematicsRecapFragmentDirections() {
    }

    public static NavDirections actionThematicsRecapToConfirm() {
        return new ActionOnlyNavDirections(R.id.action_thematics_recap_to_confirm);
    }

    public static NavDirections actionThematicsBreakdownDetail() {
        return new ActionOnlyNavDirections(R.id.action_thematics_breakdown_detail);
    }

    public static NavDirections actionThematicsExpectedDetails() {
        return new ActionOnlyNavDirections(R.id.action_thematics_expected_details);
    }

    public static NavDirections actionThematicsPastPerfDetails() {
        return new ActionOnlyNavDirections(R.id.action_thematics_past_perf_details);
    }
}
