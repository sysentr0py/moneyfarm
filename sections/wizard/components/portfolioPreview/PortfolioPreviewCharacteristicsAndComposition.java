package com.moneyfarm.sections.wizard.components.portfolioPreview;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.data.p002enum.PortfolioManagementType;
import com.moneyfarm.data.p002enum.PortfolioType;
import com.moneyfarm.databinding.EntryPortfolioPreviewLabelAndValueBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewCharacteristicsAndCompositionBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewCollapsableHeaderBinding;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPreviewCharacteristicsAndComposition.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u001a\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u001c\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u001d\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007R\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewCharacteristicsAndComposition;", "", "<init>", "()V", Session.JsonKeys.INIT, "", "binding", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewCharacteristicsAndCompositionBinding;", "select", "portfolioPreviewState", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "characteristicsPrefix", "", "compositionPrefix", "getPortfolioName", "risk", "", "getFinancialLeverage", "getLevelOfRisk", "getBenchmark", "getShortPosition", "getLowerRating", "getWeightRating", "getValueAtRisk", "getStock", "getBond", "getMoneyMarket", "getStructuredObstructions", "getEmergingCountries", "getCommodities", "getDivided", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPreviewCharacteristicsAndComposition {
    public static final int $stable = 0;
    private final String characteristicsPrefix = "wizard.component.portfolioPreview.gia.benefits.characteristics.value";
    private final String compositionPrefix = "wizard.component.portfolioPreview.gia.benefits.composition.value";

    public final void init(ScreenPortfolioPreviewCharacteristicsAndCompositionBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding = binding.characteristicsAndCompositionCompositionHeader;
        screenPortfolioPreviewCollapsableHeaderBinding.portfolioPreviewCollapsableHeader.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17851x29d95ff3(), new MfSParam[0]));
        LinkSimple portfolioPreviewCollapsableHeaderCTA = screenPortfolioPreviewCollapsableHeaderBinding.portfolioPreviewCollapsableHeaderCTA;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewCollapsableHeaderCTA, "portfolioPreviewCollapsableHeaderCTA");
        portfolioPreviewCollapsableHeaderCTA.setVisibility(8);
        ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding2 = binding.characteristicsAndCompositionCharacteristicsHeader;
        screenPortfolioPreviewCollapsableHeaderBinding2.portfolioPreviewCollapsableHeader.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17843xa3d576a5(), new MfSParam[0]));
        LinkSimple portfolioPreviewCollapsableHeaderCTA2 = screenPortfolioPreviewCollapsableHeaderBinding2.portfolioPreviewCollapsableHeaderCTA;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewCollapsableHeaderCTA2, "portfolioPreviewCollapsableHeaderCTA");
        portfolioPreviewCollapsableHeaderCTA2.setVisibility(8);
    }

    public final void select(ScreenPortfolioPreviewCharacteristicsAndCompositionBinding binding, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(portfolioPreviewState, "portfolioPreviewState");
        if (Datamanager.INSTANCE.getPlatform() == Platform.IT && PortfolioManagementType.DISCRETIONARY == portfolioPreviewState.getManagementStrategy() && PortfolioType.GIA == portfolioPreviewState.getPortfolioType()) {
            long risk = portfolioPreviewState.getRisk();
            LayoutInflater from = LayoutInflater.from(binding.getRoot().getContext());
            LinearLayout linearLayout = binding.characteristicsAndCompositionCompositionContent;
            linearLayout.removeAllViews();
            Intrinsics.checkNotNull(linearLayout);
            LinearLayout linearLayout2 = linearLayout;
            select$addEntry(linearLayout2, from, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17849x270a5c53(), new MfSParam[0]), getStock(risk));
            select$addEntry(linearLayout2, from, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17844xbab09ff2(), new MfSParam[0]), getBond(risk));
            select$addEntry(linearLayout2, from, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17848x5d6be319(), new MfSParam[0]), getMoneyMarket(risk));
            select$addEntry(linearLayout2, from, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17850x879e0cb3(), new MfSParam[0]), getStructuredObstructions(risk));
            select$addEntry(linearLayout2, from, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17847x74a1ce61(), new MfSParam[0]), getEmergingCountries(risk));
            select$addEntry(linearLayout2, from, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17845x9e71c388(), new MfSParam[0]), getCommodities(risk));
            select$addEntry(linearLayout2, from, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17846x2b6a8988(), new MfSParam[0]), getDivided(risk));
            LinearLayout linearLayout3 = binding.characteristicsAndCompositionCharacteristicsContent;
            linearLayout3.removeAllViews();
            Intrinsics.checkNotNull(linearLayout3);
            LinearLayout linearLayout4 = linearLayout3;
            select$addEntry(linearLayout4, from, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17839x598b1bbe(), new MfSParam[0]), getPortfolioName(risk));
            select$addEntry(linearLayout4, from, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17836x262bf729(), new MfSParam[0]), getFinancialLeverage(risk));
            select$addEntry(linearLayout4, from, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17837x976147f5(), new MfSParam[0]), getLevelOfRisk(risk));
            select$addEntry(linearLayout4, from, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17835x8881fd48(), new MfSParam[0]), getBenchmark(risk));
            select$addEntry(linearLayout4, from, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17840x840f5f90(), new MfSParam[0]), getShortPosition(risk));
            select$addEntry(linearLayout4, from, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17838x9d03ba09(), new MfSParam[0]), getLowerRating(risk));
            select$addEntry(linearLayout4, from, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17842xb6cd7c16(), new MfSParam[0]), getWeightRating(risk));
            select$addEntry(linearLayout4, from, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17841xbc462f7e(), new MfSParam[0]), getValueAtRisk(risk));
            LinearLayout root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(0);
            return;
        }
        LinearLayout root2 = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        root2.setVisibility(8);
    }

    private static final void select$addEntry(ViewGroup viewGroup, LayoutInflater layoutInflater, String str, String str2) {
        String str3 = str2;
        if (str3.length() > 0) {
            EntryPortfolioPreviewLabelAndValueBinding inflate = EntryPortfolioPreviewLabelAndValueBinding.inflate(layoutInflater, viewGroup, false);
            inflate.portfolioPreviewLabelAndValueEntryLabel.setText(str);
            inflate.portfolioPreviewLabelAndValueEntryValue.setText(str3);
            viewGroup.addView(inflate.getRoot());
        }
    }

    public final String getPortfolioName(long risk) {
        return MfS.INSTANCE.smithers(this.characteristicsPrefix + FileUtils.HIDDEN_PREFIX + risk + ".portfolioName", new MfSParam[0]);
    }

    public final String getFinancialLeverage(long risk) {
        return MfS.INSTANCE.smithers(this.characteristicsPrefix + FileUtils.HIDDEN_PREFIX + risk + ".financialLeverage", new MfSParam[0]);
    }

    public final String getLevelOfRisk(long risk) {
        return MfS.INSTANCE.smithers(this.characteristicsPrefix + FileUtils.HIDDEN_PREFIX + risk + ".levelOfRisk", new MfSParam[0]);
    }

    public final String getBenchmark(long risk) {
        return MfS.INSTANCE.smithers(MfS.INSTANCE.smithers(this.characteristicsPrefix + FileUtils.HIDDEN_PREFIX + risk + ".benchmark", new MfSParam[0]), new MfSParam[0]);
    }

    public final String getShortPosition(long risk) {
        return MfS.INSTANCE.smithers(this.characteristicsPrefix + FileUtils.HIDDEN_PREFIX + risk + ".shortPosition", new MfSParam[0]);
    }

    public final String getLowerRating(long risk) {
        return MfS.INSTANCE.smithers(this.characteristicsPrefix + FileUtils.HIDDEN_PREFIX + risk + ".lowerRating", new MfSParam[0]);
    }

    public final String getWeightRating(long risk) {
        return MfS.INSTANCE.smithers(this.characteristicsPrefix + FileUtils.HIDDEN_PREFIX + risk + ".weightRating", new MfSParam[0]);
    }

    public final String getValueAtRisk(long risk) {
        return MfS.INSTANCE.smithers(this.characteristicsPrefix + FileUtils.HIDDEN_PREFIX + risk + ".valueAtRisk", new MfSParam[0]);
    }

    public final String getStock(long risk) {
        return MfS.INSTANCE.smithers(this.compositionPrefix + FileUtils.HIDDEN_PREFIX + risk + ".stock", new MfSParam[0]);
    }

    public final String getBond(long risk) {
        return MfS.INSTANCE.smithers(this.compositionPrefix + FileUtils.HIDDEN_PREFIX + risk + ".bond", new MfSParam[0]);
    }

    public final String getMoneyMarket(long risk) {
        return MfS.INSTANCE.smithers(this.compositionPrefix + FileUtils.HIDDEN_PREFIX + risk + ".moneyMarket", new MfSParam[0]);
    }

    public final String getStructuredObstructions(long risk) {
        return MfS.INSTANCE.smithers(this.compositionPrefix + FileUtils.HIDDEN_PREFIX + risk + ".structuredObstructions", new MfSParam[0]);
    }

    public final String getEmergingCountries(long risk) {
        return MfS.INSTANCE.smithers(this.compositionPrefix + FileUtils.HIDDEN_PREFIX + risk + ".emergingCountries", new MfSParam[0]);
    }

    public final String getCommodities(long risk) {
        return MfS.INSTANCE.smithers(this.compositionPrefix + FileUtils.HIDDEN_PREFIX + risk + ".commodities", new MfSParam[0]);
    }

    public final String getDivided(long risk) {
        return MfS.INSTANCE.smithers(this.compositionPrefix + FileUtils.HIDDEN_PREFIX + risk + ".divided", new MfSParam[0]);
    }
}
