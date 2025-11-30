package com.moneyfarm.sections.portfolio.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.data.p002enum.PortfolioType;
import com.moneyfarm.databinding.EntryPortfolioDetailTaxAllowanceBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.portfolio.models.PortfolioTaxAllowanceViewHolderModel;
import com.moneyfarm.ui.BlurTextView;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioTaxAllowanceViewHolder.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioTaxAllowanceViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryPortfolioDetailTaxAllowanceBinding;", "parent", "Landroid/view/ViewGroup;", "portfolioType", "Lcom/moneyfarm/data/enum/PortfolioType;", "<init>", "(Lcom/moneyfarm/databinding/EntryPortfolioDetailTaxAllowanceBinding;Landroid/view/ViewGroup;Lcom/moneyfarm/data/enum/PortfolioType;)V", "getBinding", "()Lcom/moneyfarm/databinding/EntryPortfolioDetailTaxAllowanceBinding;", "getPortfolioType", "()Lcom/moneyfarm/data/enum/PortfolioType;", "setItem", "", "item", "Lcom/moneyfarm/sections/portfolio/models/PortfolioTaxAllowanceViewHolderModel;", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioTaxAllowanceViewHolder extends AbsPortfolioViewHolder {
    private final EntryPortfolioDetailTaxAllowanceBinding binding;
    private final PortfolioType portfolioType;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioTaxAllowanceViewHolder(EntryPortfolioDetailTaxAllowanceBinding binding, ViewGroup parent, PortfolioType portfolioType) {
        super(binding.getRoot(), parent);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(portfolioType, "portfolioType");
        this.binding = binding;
        this.portfolioType = portfolioType;
    }

    public final EntryPortfolioDetailTaxAllowanceBinding getBinding() {
        return this.binding;
    }

    public final PortfolioType getPortfolioType() {
        return this.portfolioType;
    }

    /* compiled from: PortfolioTaxAllowanceViewHolder.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioTaxAllowanceViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioTaxAllowanceViewHolder;", "parent", "Landroid/view/ViewGroup;", "portfolioType", "Lcom/moneyfarm/data/enum/PortfolioType;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioTaxAllowanceViewHolder get(ViewGroup parent, PortfolioType portfolioType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(portfolioType, "portfolioType");
            EntryPortfolioDetailTaxAllowanceBinding inflate = EntryPortfolioDetailTaxAllowanceBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new PortfolioTaxAllowanceViewHolder(inflate, parent, portfolioType);
        }
    }

    public final void setItem(PortfolioTaxAllowanceViewHolderModel item, final Fragment fragment) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.setItem(item);
        BigDecimal subtract = item.getMax().subtract(item.getRemaining());
        Intrinsics.checkNotNullExpressionValue(subtract, "subtract(...)");
        this.binding.taxInvestedLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13011getAllowanceCardLabelContributionJxLJQgU(), new MfSParam[0]));
        BlurTextView blurTextView = this.binding.taxInvestedValue;
        blurTextView.setBlurSupport(true);
        blurTextView.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, subtract, false, null, 6, null), Boolean.valueOf(item.getIsPrivateModeEnabled()));
        this.binding.taxRemainingLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13012getAllowanceCardLabelContributionLeftJxLJQgU(), new MfSParam[0]));
        BlurTextView blurTextView2 = this.binding.taxRemainingValue;
        blurTextView2.setBlurSupport(true);
        blurTextView2.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, item.getRemaining(), false, null, 6, null), Boolean.valueOf(item.getIsPrivateModeEnabled()));
        if (Intrinsics.areEqual(item.getRemaining(), BigDecimal.ZERO)) {
            this.binding.taxContributionProgress.setColor(R.color.InterfaceFeedbackPositiveStrong, R.color.InterfaceFeedbackPositiveStrong);
        } else if (subtract.compareTo(BigDecimal.ZERO) > 0) {
            this.binding.taxContributionProgress.setColor(R.color.InterfaceNeutralLightest, R.color.InterfaceFeedbackInfoRegular);
        } else {
            this.binding.taxContributionProgress.setColor(R.color.InterfaceNeutralLightest, R.color.InterfaceNeutralLightest);
        }
        this.binding.taxContributionProgress.animateProgress(subtract, item.getMax());
        TextView titleView = getTitleView();
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("information-circle");
        Context context = titleView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        titleView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, icon.drawable(context, Unicons.Common.InfoCircleSmall.getSize(), 0, R.color.InterfaceNeutralLight), (Drawable) null);
        titleView.setCompoundDrawablePadding(this.itemView.getResources().getDimensionPixelSize(com.moneyfarm.R.dimen.CommonMargin8));
        titleView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioTaxAllowanceViewHolder$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioTaxAllowanceViewHolder.setItem$lambda$5$lambda$4(PortfolioTaxAllowanceViewHolder.this, fragment, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$5$lambda$4(PortfolioTaxAllowanceViewHolder portfolioTaxAllowanceViewHolder, Fragment fragment, View view) {
        Context context = portfolioTaxAllowanceViewHolder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BottomSheetContent uniconsIconWithRoundBG$default = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null);
        MfS.Companion companion = MfS.INSTANCE;
        String m13015getAllowanceCardTooltipTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13015getAllowanceCardTooltipTitleJxLJQgU();
        MfSParam.Key.Product product = MfSParam.Key.Product.INSTANCE;
        String lowerCase = portfolioTaxAllowanceViewHolder.portfolioType.getKey().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        BottomSheetContent header = uniconsIconWithRoundBG$default.setHeader(companion.m12700smithersCeaDx_A(m13015getAllowanceCardTooltipTitleJxLJQgU, new MfSParam(product, lowerCase)));
        CommonUtils.Companion companion2 = CommonUtils.INSTANCE;
        MfS.Companion companion3 = MfS.INSTANCE;
        String m13014getAllowanceCardTooltipTextJxLJQgU = MfSSmithersKey.INSTANCE.m13014getAllowanceCardTooltipTextJxLJQgU();
        MfSParam.Key.Product product2 = MfSParam.Key.Product.INSTANCE;
        String lowerCase2 = portfolioTaxAllowanceViewHolder.portfolioType.getKey().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        BottomSheetContent text = header.setText(companion2.fromHtmlCompat(companion3.m12700smithersCeaDx_A(m13014getAllowanceCardTooltipTextJxLJQgU, new MfSParam(product2, lowerCase2))));
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(fragment), text, null, 2, null);
        BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioTaxAllowanceViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }
}
