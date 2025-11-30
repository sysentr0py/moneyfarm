package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryInvestmentsSectionTitleBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.sections.dashboard.shared.models.SubSectionTitleRow;
import com.moneyfarm.sections.dashboard.shared.models.UiModelLinkSimpleCta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderSubSectionTitle.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderSubSectionTitle;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryInvestmentsSectionTitleBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryInvestmentsSectionTitleBinding;)V", "setItem", "", "item", "Lcom/moneyfarm/sections/dashboard/shared/models/SubSectionTitleRow;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderSubSectionTitle extends RecyclerView.ViewHolder {
    private final EntryInvestmentsSectionTitleBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderSubSectionTitle(EntryInvestmentsSectionTitleBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    /* compiled from: ViewHolderSubSectionTitle.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderSubSectionTitle$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderSubSectionTitle;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderSubSectionTitle get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryInvestmentsSectionTitleBinding inflate = EntryInvestmentsSectionTitleBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolderSubSectionTitle(inflate);
        }
    }

    public final void setItem(SubSectionTitleRow item) {
        Drawable drawable;
        boolean z;
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = this.binding.sectionTitleTitle;
        Intrinsics.checkNotNull(textView);
        DSExtensionsKt.setTextStyle(textView, Integer.valueOf(R.style.Label2));
        DSExtensionsKt.setTextColorRes(textView, R.color.TextLabelRegular);
        textView.setText(item.getTitle());
        IconInterface infoIcon = item.getInfoIcon();
        if (infoIcon != null) {
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            drawable = IconInterface.drawable$default(infoIcon, context, 16, 0, R.color.InterfaceNeutralRegular, 4, null);
        } else {
            drawable = null;
        }
        textView.setCompoundDrawables(null, null, drawable, null);
        final Function1<View, Unit> infoCallback = item.getInfoCallback();
        if (infoCallback != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderSubSectionTitle$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function1.this.invoke(view);
                }
            });
        }
        LinkSimple linkSimple = this.binding.sectionTitleCta;
        Intrinsics.checkNotNull(linkSimple);
        LinkSimple linkSimple2 = linkSimple;
        UiModelLinkSimpleCta cta = item.getCta();
        if (cta != null) {
            linkSimple.setStyle(cta.getStyle());
            linkSimple.setText(cta.getLabel());
            linkSimple.setOnClickListener(cta.getListener());
            z = true;
        } else {
            z = false;
        }
        linkSimple2.setVisibility(z ? 0 : 8);
    }
}
