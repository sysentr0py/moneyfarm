package com.moneyfarm.core.facilities.implementations;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.kaleyra.collaboration_suite_utils.logging.PriorityLogger;
import com.moneyfarm.core.facilities.implementations.BandyerFacility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BandyerFacility.kt */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, d2 = {"com/moneyfarm/core/facilities/implementations/BandyerFacility$1$1", "Lcom/kaleyra/collaboration_suite_utils/logging/PriorityLogger;", "debug", "", "tag", "", "message", "error", "info", "verbose", "warn", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BandyerFacility$1$1 extends PriorityLogger {
    BandyerFacility$1$1() {
        super(0);
    }

    @Override // com.kaleyra.collaboration_suite_utils.logging.BaseLogger
    public void debug(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        BandyerFacility.Companion.log$default(BandyerFacility.INSTANCE, message, 0, 2, null);
    }

    @Override // com.kaleyra.collaboration_suite_utils.logging.BaseLogger
    public void error(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        BandyerFacility.INSTANCE.log(message, 6);
    }

    @Override // com.kaleyra.collaboration_suite_utils.logging.BaseLogger
    public void info(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        BandyerFacility.INSTANCE.log(message, 4);
    }

    @Override // com.kaleyra.collaboration_suite_utils.logging.BaseLogger
    public void verbose(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        BandyerFacility.INSTANCE.log(message, 2);
    }

    @Override // com.kaleyra.collaboration_suite_utils.logging.BaseLogger
    public void warn(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        BandyerFacility.INSTANCE.log(message, 5);
    }
}
