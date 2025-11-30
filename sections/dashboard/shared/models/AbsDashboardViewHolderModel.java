package com.moneyfarm.sections.dashboard.shared.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.viewholder.AbsViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsDashboardViewHolderModel.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "Lcom/moneyfarm/ui/viewholder/AbsViewHolderModel;", "viewHolderState", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "hash", "Ljava/util/UUID;", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/util/UUID;)V", "getHash", "()Ljava/util/UUID;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsDashboardViewHolderModel extends AbsViewHolderModel {
    public static final int $stable = 8;
    private final UUID hash;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ AbsDashboardViewHolderModel(ViewHolderState viewHolderState, UUID uuid, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, uuid);
        if ((i & 2) != 0) {
            uuid = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "randomUUID(...)");
        }
    }

    public final UUID getHash() {
        return this.hash;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsDashboardViewHolderModel(ViewHolderState viewHolderState, UUID hash) {
        super(viewHolderState, 0, "not-used");
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        Intrinsics.checkNotNullParameter(hash, "hash");
        this.hash = hash;
    }
}
