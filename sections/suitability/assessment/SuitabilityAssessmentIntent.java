package com.moneyfarm.sections.suitability.assessment;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: SuitabilityAssessmentIntent.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentIntent;", "", "<init>", "()V", "TryAgain", "Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentIntent$TryAgain;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class SuitabilityAssessmentIntent {
    public static final int $stable = 0;

    public /* synthetic */ SuitabilityAssessmentIntent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: SuitabilityAssessmentIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentIntent$TryAgain;", "Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentIntent;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class TryAgain extends SuitabilityAssessmentIntent {
        public static final int $stable = 0;
        public static final TryAgain INSTANCE = new TryAgain();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TryAgain)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 842516248;
        }

        public String toString() {
            return "TryAgain";
        }

        private TryAgain() {
            super(null);
        }
    }

    private SuitabilityAssessmentIntent() {
    }
}
