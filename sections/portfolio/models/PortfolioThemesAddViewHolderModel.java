package com.moneyfarm.sections.portfolio.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioThemesAddViewHolderModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioThemesAddViewHolderModel;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "ctaCallback", "Lkotlin/Function0;", "", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Lkotlin/jvm/functions/Function0;)V", "getCtaCallback", "()Lkotlin/jvm/functions/Function0;", "title", "", "getTitle", "()Ljava/lang/String;", "content", "getContent", "illustration", "", "getIllustration", "()I", "ctaLabel", "getCtaLabel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioThemesAddViewHolderModel extends AbsPortfolioViewHolderModel {
    public static final int $stable = 8;
    private final Function0<Unit> ctaCallback;

    public final Function0<Unit> getCtaCallback() {
        return this.ctaCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioThemesAddViewHolderModel(ViewHolderState state, Function0<Unit> ctaCallback) {
        super(state, AbsPortfolioViewHolderModel.Weight.ThemesAdd, "portfolio-themes-add", PortfolioDetailCardType.ThemesAdd, null, null, null, 96, null);
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(ctaCallback, "ctaCallback");
        this.ctaCallback = ctaCallback;
    }

    public final String getTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15855getPortfolioProductThemesTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getContent() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15853getPortfolioProductThemesContentJxLJQgU(), new MfSParam[0]);
    }

    public final int getIllustration() {
        return R.drawable.illustration_thematics_plant;
    }

    public final String getCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15854getPortfolioProductThemesCtaJxLJQgU(), new MfSParam[0]);
    }
}
