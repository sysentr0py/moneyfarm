package com.moneyfarm.sections.thematics.fragments.recap.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsViewHolderType;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicsRecapHeaderViewHolderModel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapHeaderViewHolderModel;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/AbsThematicsRecapViewHolderModel;", "title", "", "<init>", "(Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsRecapHeaderViewHolderModel extends AbsThematicsRecapViewHolderModel {
    public static final int $stable = 0;
    private final String title;

    public final String getTitle() {
        return this.title;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsRecapHeaderViewHolderModel(String title) {
        super(ViewHolderState.READY, 0, "header", ThematicsViewHolderType.Header.INSTANCE, null, 16, null);
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
    }
}
