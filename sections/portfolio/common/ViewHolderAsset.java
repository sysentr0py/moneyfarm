package com.moneyfarm.sections.portfolio.common;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.databinding.EntryPortfolioDetailAssetBinding;
import com.moneyfarm.databinding.EntryPortfolioDetailAssetInstrumentBinding;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.InstrumentDetailActivity;
import com.moneyfarm.sections.portfolio.common.ViewHolderAsset;
import com.moneyfarm.ui.BlurTextView;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderAsset.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/ViewHolderAsset;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryPortfolioDetailAssetBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryPortfolioDetailAssetBinding;)V", "getBinding", "()Lcom/moneyfarm/databinding/EntryPortfolioDetailAssetBinding;", "setItem", "", "item", "Lkotlin/Pair;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity$Asset;", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity$Asset$Instrument;", "blurText", "", "portfolioId", "", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderAsset extends RecyclerView.ViewHolder {
    private final EntryPortfolioDetailAssetBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<SoftReference<View>> sInstrumentViews = new ArrayList();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderAsset(EntryPortfolioDetailAssetBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    public final EntryPortfolioDetailAssetBinding getBinding() {
        return this.binding;
    }

    /* compiled from: ViewHolderAsset.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J.\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/ViewHolderAsset$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/portfolio/common/ViewHolderAsset;", "parent", "Landroid/view/ViewGroup;", "sInstrumentViews", "", "Ljava/lang/ref/SoftReference;", "Landroid/view/View;", "getInstrumentBinding", "Lcom/moneyfarm/databinding/EntryPortfolioDetailAssetInstrumentBinding;", "recycleInstrumentViews", "", "setAssetInstruments", "items", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity$Asset$Instrument;", "blurText", "", "portfolioId", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderAsset get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryPortfolioDetailAssetBinding inflate = EntryPortfolioDetailAssetBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolderAsset(inflate);
        }

        private final EntryPortfolioDetailAssetInstrumentBinding getInstrumentBinding(ViewGroup parent) {
            EntryPortfolioDetailAssetInstrumentBinding bind;
            while (ViewHolderAsset.sInstrumentViews.size() > 0) {
                SoftReference softReference = (SoftReference) CollectionsKt.first(ViewHolderAsset.sInstrumentViews);
                ViewHolderAsset.sInstrumentViews.remove(softReference);
                View view = (View) softReference.get();
                if (view != null && (bind = EntryPortfolioDetailAssetInstrumentBinding.bind(view)) != null) {
                    return bind;
                }
            }
            EntryPortfolioDetailAssetInstrumentBinding inflate = EntryPortfolioDetailAssetInstrumentBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return inflate;
        }

        private final void recycleInstrumentViews(ViewGroup parent) {
            while (parent.getChildCount() > 0) {
                View childAt = parent.getChildAt(0);
                ViewHolderAsset.sInstrumentViews.add(new SoftReference(childAt));
                parent.removeView(childAt);
            }
        }

        private static final void setAssetInstruments$addInstrumentView(final String str, ViewGroup viewGroup, final PortfolioCompositionEntity.Asset.Instrument instrument, boolean z) {
            EntryPortfolioDetailAssetInstrumentBinding instrumentBinding = ViewHolderAsset.INSTANCE.getInstrumentBinding(viewGroup);
            viewGroup.addView(instrumentBinding.getRoot());
            instrumentBinding.name.setText(instrument.getDisplayName());
            instrumentBinding.sharesLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15251getPortfolioAssetsInstrumentQuantityJxLJQgU(), new MfSParam[0]));
            BlurTextView blurTextView = instrumentBinding.sharesValue;
            blurTextView.setBlurSupport(z);
            blurTextView.setText(MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, instrument.getQuantity(), 0, 0, 6, null), Boolean.valueOf(z));
            instrumentBinding.sideLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15241getPortfolioAssetsInstrumentPerformanceJxLJQgU(), new MfSParam[0]));
            instrumentBinding.sideValue.setText("");
            instrumentBinding.amountLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15247getPortfolioAssetsInstrumentPriceJxLJQgU(), new MfSParam[0]));
            BlurTextView.setText$default(instrumentBinding.amountValue, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, instrument.getPrice().doubleValue(), false, false, (String) null, false, 30, (Object) null), null, 2, null);
            ViewUtils.Companion companion = ViewUtils.INSTANCE;
            Double valueOf = Double.valueOf(instrument.getPerformanceNet());
            TextView sideValue = instrumentBinding.sideValue;
            Intrinsics.checkNotNullExpressionValue(sideValue, "sideValue");
            companion.setPerformance(valueOf, sideValue, true);
            instrumentBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.common.ViewHolderAsset$Companion$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewHolderAsset.Companion.setAssetInstruments$addInstrumentView$lambda$2(PortfolioCompositionEntity.Asset.Instrument.this, str, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setAssetInstruments$addInstrumentView$lambda$2(PortfolioCompositionEntity.Asset.Instrument instrument, String str, View view) {
            InstrumentDetailActivity.INSTANCE.launch(view.getContext(), instrument.getId(), str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setAssetInstruments(ViewGroup parent, List<PortfolioCompositionEntity.Asset.Instrument> items, boolean blurText, String portfolioId) {
            recycleInstrumentViews(parent);
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                setAssetInstruments$addInstrumentView(portfolioId, parent, (PortfolioCompositionEntity.Asset.Instrument) it.next(), blurText);
            }
            parent.setVisibility(parent.getChildCount() > 0 ? 0 : 8);
        }
    }

    public static /* synthetic */ void setItem$default(ViewHolderAsset viewHolderAsset, Pair pair, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        viewHolderAsset.setItem(pair, z, str);
    }

    public final void setItem(Pair<PortfolioCompositionEntity.Asset, ? extends List<PortfolioCompositionEntity.Asset.Instrument>> item, boolean blurText, String portfolioId) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        this.binding.border.setBackgroundResource(DomainmodelExtensionsKt.getAssetColorRes(item.getFirst()));
        this.binding.label.setText(MfS.INSTANCE.smithers(item.getFirst().getNameKey(), new MfSParam[0]));
        BlurTextView blurTextView = this.binding.amount;
        blurTextView.setBlurSupport(blurText);
        blurTextView.setText(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, item.getFirst().getMarketValue().doubleValue(), false, false, (String) null, false, 30, (Object) null), Boolean.valueOf(blurText));
        Companion companion = INSTANCE;
        LinearLayout instruments = this.binding.instruments;
        Intrinsics.checkNotNullExpressionValue(instruments, "instruments");
        companion.setAssetInstruments(instruments, item.getSecond(), blurText, portfolioId);
    }
}
