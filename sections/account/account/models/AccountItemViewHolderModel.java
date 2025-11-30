package com.moneyfarm.sections.account.account.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.common.ViewHolderCellSelectionDetailedCardSlice;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountItemViewHolderModel.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/account/models/AccountItemViewHolderModel;", "Lcom/moneyfarm/sections/account/account/models/AbsAccountViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "items", "", "Lcom/moneyfarm/sections/account/account/models/AccountItemViewHolderModel$SectionItem;", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "SectionItem", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AccountItemViewHolderModel extends AbsAccountViewHolderModel {
    public static final int $stable = 8;
    private final List<SectionItem> items;

    public /* synthetic */ AccountItemViewHolderModel(ViewHolderState viewHolderState, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<SectionItem> getItems() {
        return this.items;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AccountItemViewHolderModel(ViewHolderState state, List<? extends SectionItem> items) {
        super(AccountViewHolderType.Items, state, 1, "clickable-items");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
    }

    /* compiled from: AccountItemViewHolderModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/account/account/models/AccountItemViewHolderModel$SectionItem;", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$CellEntry;", "ClickableItem", "Spacer", "Lcom/moneyfarm/sections/account/account/models/AccountItemViewHolderModel$SectionItem$ClickableItem;", "Lcom/moneyfarm/sections/account/account/models/AccountItemViewHolderModel$SectionItem$Spacer;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface SectionItem extends ViewHolderCellSelectionDetailedCardSlice.CellEntry {

        /* compiled from: AccountItemViewHolderModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/account/account/models/AccountItemViewHolderModel$SectionItem$Spacer;", "Lcom/moneyfarm/sections/account/account/models/AccountItemViewHolderModel$SectionItem;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Spacer implements SectionItem {
            public static final int $stable = 0;
        }

        /* compiled from: AccountItemViewHolderModel.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BY\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/account/account/models/AccountItemViewHolderModel$SectionItem$ClickableItem;", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$Entry;", "Lcom/moneyfarm/sections/account/account/models/AccountItemViewHolderModel$SectionItem;", "title", "", "subtitle", "iconRes", "", "iconColorFilter", "hasDetails", "", "uniconsIcon", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconParams;", "uniconsIconRounded", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconRounded;", "callback", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/Integer;ZLcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconParams;Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedCardSlice$UniconsIconRounded;Landroid/view/View$OnClickListener;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class ClickableItem extends ViewHolderCellSelectionDetailedCardSlice.Entry implements SectionItem {
            public static final int $stable = 8;

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* synthetic */ ClickableItem(CharSequence charSequence, CharSequence charSequence2, int i, Integer num, boolean z, ViewHolderCellSelectionDetailedCardSlice.UniconsIconParams uniconsIconParams, ViewHolderCellSelectionDetailedCardSlice.UniconsIconRounded uniconsIconRounded, View.OnClickListener onClickListener, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(charSequence, charSequence2, i, num, z, uniconsIconParams, r9, r10);
                View.OnClickListener onClickListener2;
                ViewHolderCellSelectionDetailedCardSlice.UniconsIconRounded uniconsIconRounded2;
                num = (i2 & 8) != 0 ? null : num;
                z = (i2 & 16) != 0 ? true : z;
                uniconsIconParams = (i2 & 32) != 0 ? null : uniconsIconParams;
                if ((i2 & 64) != 0) {
                    onClickListener2 = onClickListener;
                    uniconsIconRounded2 = null;
                } else {
                    onClickListener2 = onClickListener;
                    uniconsIconRounded2 = uniconsIconRounded;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ClickableItem(CharSequence title, CharSequence subtitle, int i, Integer num, boolean z, ViewHolderCellSelectionDetailedCardSlice.UniconsIconParams uniconsIconParams, ViewHolderCellSelectionDetailedCardSlice.UniconsIconRounded uniconsIconRounded, View.OnClickListener onClickListener) {
                super(title, subtitle, i, num, z, uniconsIconParams, uniconsIconRounded, onClickListener);
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            }
        }
    }
}
