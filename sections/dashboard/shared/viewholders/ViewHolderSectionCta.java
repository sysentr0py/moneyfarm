package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryInvestmentsSectionCtaBinding;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.sections.dashboard.shared.models.SectionCtaRow;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderSectionCta.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderSectionCta;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryInvestmentsSectionCtaBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryInvestmentsSectionCtaBinding;)V", "setItem", "", "item", "Lcom/moneyfarm/sections/dashboard/shared/models/SectionCtaRow;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderSectionCta extends RecyclerView.ViewHolder {
    private final EntryInvestmentsSectionCtaBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ViewHolderSectionCta(EntryInvestmentsSectionCtaBinding entryInvestmentsSectionCtaBinding, DefaultConstructorMarker defaultConstructorMarker) {
        this(entryInvestmentsSectionCtaBinding);
    }

    private ViewHolderSectionCta(EntryInvestmentsSectionCtaBinding entryInvestmentsSectionCtaBinding) {
        super(entryInvestmentsSectionCtaBinding.getRoot());
        this.binding = entryInvestmentsSectionCtaBinding;
    }

    /* compiled from: ViewHolderSectionCta.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderSectionCta$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderSectionCta;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderSectionCta get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryInvestmentsSectionCtaBinding inflate = EntryInvestmentsSectionCtaBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolderSectionCta(inflate, null);
        }
    }

    public final void setItem(SectionCtaRow item) {
        Intrinsics.checkNotNullParameter(item, "item");
        LinkSimple linkSimple = this.binding.sectionCta;
        linkSimple.setStyle(item.getCta().getStyle());
        linkSimple.setText(item.getCta().getLabel());
        linkSimple.setOnClickListener(item.getCta().getListener());
    }
}
