package com.moneyfarm.sections.stories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.stories.StoriesContentUIModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoriesContentUIModelDummy.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\u0006"}, d2 = {"dummyStories", "Lcom/moneyfarm/sections/stories/StoriesContentUIModel;", "Lcom/moneyfarm/sections/stories/StoriesContentUIModel$Companion;", "withFooter", "", "withScoreBox", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class StoriesContentUIModelDummyKt {
    public static /* synthetic */ StoriesContentUIModel dummyStories$default(StoriesContentUIModel.Companion companion, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        return dummyStories(companion, z, z2);
    }

    public static final StoriesContentUIModel dummyStories(StoriesContentUIModel.Companion companion, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        throw new IllegalStateException("No dummy stories in release builds");
    }
}
