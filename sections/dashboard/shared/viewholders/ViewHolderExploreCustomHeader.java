package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryExploreCustomHeaderBinding;
import com.moneyfarm.sections.dashboard.shared.models.ExploreCustomHeaderRow;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.models.UiModelCta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderExploreCustomHeader.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderExploreCustomHeader;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryExploreCustomHeaderBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryExploreCustomHeaderBinding;)V", "setItem", "", "headerRow", "Lcom/moneyfarm/sections/dashboard/shared/models/ExploreCustomHeaderRow;", "onAction", "Lkotlin/Function1;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderExploreCustomHeader extends RecyclerView.ViewHolder {
    private final EntryExploreCustomHeaderBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ViewHolderExploreCustomHeader(EntryExploreCustomHeaderBinding entryExploreCustomHeaderBinding, DefaultConstructorMarker defaultConstructorMarker) {
        this(entryExploreCustomHeaderBinding);
    }

    private ViewHolderExploreCustomHeader(EntryExploreCustomHeaderBinding entryExploreCustomHeaderBinding) {
        super(entryExploreCustomHeaderBinding.getRoot());
        this.binding = entryExploreCustomHeaderBinding;
    }

    /* compiled from: ViewHolderExploreCustomHeader.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderExploreCustomHeader$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderExploreCustomHeader;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderExploreCustomHeader get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryExploreCustomHeaderBinding inflate = EntryExploreCustomHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolderExploreCustomHeader(inflate, null);
        }
    }

    public final void setItem(final ExploreCustomHeaderRow headerRow, final Function1<? super UiModelCta.Action, Unit> onAction) {
        Intrinsics.checkNotNullParameter(headerRow, "headerRow");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        EntryExploreCustomHeaderBinding entryExploreCustomHeaderBinding = this.binding;
        entryExploreCustomHeaderBinding.exploreCustomHeaderTitle.setText(headerRow.getTitle());
        entryExploreCustomHeaderBinding.exploreCustomHeaderSubtitle.setText(headerRow.getSubtitle());
        entryExploreCustomHeaderBinding.exploreCustomHeaderJourneyTitle.setText(headerRow.getJourneyTitle());
        entryExploreCustomHeaderBinding.exploreCustomHeaderJourneySubtitle.setText(headerRow.getSubtitle());
        entryExploreCustomHeaderBinding.exploreCustomHeaderCtaSeparator.setText(headerRow.getCtaSeparator());
        ButtonSimple buttonSimple = entryExploreCustomHeaderBinding.exploreCustomHeaderCtaPrimary;
        buttonSimple.setStyle(headerRow.getCtaPrimary().getStyle());
        ButtonSimple.setText$default(buttonSimple, headerRow.getCtaPrimary().getLabel(), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderExploreCustomHeader$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewHolderExploreCustomHeader.setItem$lambda$4$lambda$1$lambda$0(Function1.this, headerRow, view);
            }
        });
        ButtonSimple buttonSimple2 = entryExploreCustomHeaderBinding.exploreCustomHeaderCtaSecondary;
        buttonSimple2.setStyle(headerRow.getCtaSecondary().getStyle());
        ButtonSimple.setText$default(buttonSimple2, headerRow.getCtaSecondary().getLabel(), false, 2, null);
        buttonSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderExploreCustomHeader$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewHolderExploreCustomHeader.setItem$lambda$4$lambda$3$lambda$2(Function1.this, headerRow, view);
            }
        });
        entryExploreCustomHeaderBinding.exploreCustomHeaderJourneyIllustration.setImageResource(headerRow.getIllustration());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$4$lambda$1$lambda$0(Function1 function1, ExploreCustomHeaderRow exploreCustomHeaderRow, View view) {
        function1.invoke(exploreCustomHeaderRow.getCtaPrimary().getAction());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$4$lambda$3$lambda$2(Function1 function1, ExploreCustomHeaderRow exploreCustomHeaderRow, View view) {
        function1.invoke(exploreCustomHeaderRow.getCtaSecondary().getAction());
    }
}
