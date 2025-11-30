package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryPageHeaderBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.sections.dashboard.shared.models.PageHeaderRow;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderPageHeader.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderPageHeader;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryPageHeaderBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryPageHeaderBinding;)V", "setItem", "", "headerRow", "Lcom/moneyfarm/sections/dashboard/shared/models/PageHeaderRow;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderPageHeader extends RecyclerView.ViewHolder {
    private final EntryPageHeaderBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ViewHolderPageHeader(EntryPageHeaderBinding entryPageHeaderBinding, DefaultConstructorMarker defaultConstructorMarker) {
        this(entryPageHeaderBinding);
    }

    private ViewHolderPageHeader(EntryPageHeaderBinding entryPageHeaderBinding) {
        super(entryPageHeaderBinding.getRoot());
        this.binding = entryPageHeaderBinding;
    }

    /* compiled from: ViewHolderPageHeader.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderPageHeader$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderPageHeader;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderPageHeader get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryPageHeaderBinding inflate = EntryPageHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolderPageHeader(inflate, null);
        }
    }

    public final void setItem(PageHeaderRow headerRow) {
        Intrinsics.checkNotNullParameter(headerRow, "headerRow");
        EntryPageHeaderBinding entryPageHeaderBinding = this.binding;
        entryPageHeaderBinding.pageHeaderTitle.setText(headerRow.getTitle());
        TextView pageHeaderSubtitle = entryPageHeaderBinding.pageHeaderSubtitle;
        Intrinsics.checkNotNullExpressionValue(pageHeaderSubtitle, "pageHeaderSubtitle");
        DSExtensionsKt.setTextAndHideIfEmpty(pageHeaderSubtitle, headerRow.getSubtitle());
    }
}
