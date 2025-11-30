package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryInvestmentsEmptySectionBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.sections.dashboard.shared.models.EmptySectionRow;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderEmptySection.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderEmptySection;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryInvestmentsEmptySectionBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryInvestmentsEmptySectionBinding;)V", "setItem", "", "item", "Lcom/moneyfarm/sections/dashboard/shared/models/EmptySectionRow;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderEmptySection extends RecyclerView.ViewHolder {
    private final EntryInvestmentsEmptySectionBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderEmptySection(EntryInvestmentsEmptySectionBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    /* compiled from: ViewHolderEmptySection.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderEmptySection$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderEmptySection;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderEmptySection get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryInvestmentsEmptySectionBinding inflate = EntryInvestmentsEmptySectionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolderEmptySection(inflate);
        }
    }

    public final void setItem(EmptySectionRow item) {
        Intrinsics.checkNotNullParameter(item, "item");
        EmptySectionRow.RoundedIcon icon = item.getIcon();
        if (icon != null) {
            ImageView entryEmptySectionIcon = this.binding.entryEmptySectionIcon;
            Intrinsics.checkNotNullExpressionValue(entryEmptySectionIcon, "entryEmptySectionIcon");
            isNotAttached.setUniconsIconWithRoundBGAndHideIfEmpty(entryEmptySectionIcon, icon.getIcon(), 16, 32, icon.getIconColorRes(), icon.getBgColorRes());
        } else {
            ImageView entryEmptySectionIcon2 = this.binding.entryEmptySectionIcon;
            Intrinsics.checkNotNullExpressionValue(entryEmptySectionIcon2, "entryEmptySectionIcon");
            entryEmptySectionIcon2.setVisibility(8);
        }
        TextView entryEmptySectionTitle = this.binding.entryEmptySectionTitle;
        Intrinsics.checkNotNullExpressionValue(entryEmptySectionTitle, "entryEmptySectionTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(entryEmptySectionTitle, MfS.INSTANCE.m12700smithersCeaDx_A(item.m18593getTitleKeyJxLJQgU(), new MfSParam[0]));
        TextView entryEmptySectionText = this.binding.entryEmptySectionText;
        Intrinsics.checkNotNullExpressionValue(entryEmptySectionText, "entryEmptySectionText");
        DSExtensionsKt.setTextAndHideIfEmpty(entryEmptySectionText, MfS.INSTANCE.m12700smithersCeaDx_A(item.m18592getTextKeyJxLJQgU(), new MfSParam[0]));
    }
}
