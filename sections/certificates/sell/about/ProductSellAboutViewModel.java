package com.moneyfarm.sections.certificates.sell.about;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.sell.SharedComposable;
import com.moneyfarm.sections.certificates.sell.about.models.AboutState;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ProductSellAboutViewModel.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001!B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/about/ProductSellAboutViewModel;", "Lcom/moneyfarm/MfViewModel;", "arguments", "Landroid/os/Bundle;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/navigation/routing/NavigationFlow;)V", "instrumentDetail", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "portfolioId", "", "sideEffectChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/certificates/sell/about/ProductSellAboutViewModel$SideEffect;", "sideEffectFlow", "Lkotlinx/coroutines/flow/Flow;", "getSideEffectFlow", "()Lkotlinx/coroutines/flow/Flow;", "introStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/sections/certificates/sell/about/models/AboutState;", "getIntroStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_confirmationState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "confirmationState", "getConfirmationState", "onChangeConfirmationCheckbox", "", "checked", "", "SideEffect", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSellAboutViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<AboutState> _confirmationState;
    private final StateFlow<AboutState> confirmationState;
    private final DetailedInstrumentEntity instrumentDetail;
    private final StateFlow<AboutState> introStateFlow;
    private final NavigationFlow<GsRoute> navigationFlow;
    private final String portfolioId;
    private final Channel<SideEffect> sideEffectChannel;

    public ProductSellAboutViewModel(Bundle bundle, NavigationFlow<GsRoute> navigationFlow) {
        DetailedInstrumentEntity detailedInstrumentEntity;
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        this.navigationFlow = navigationFlow;
        if (bundle == null || (detailedInstrumentEntity = (DetailedInstrumentEntity) ((Parcelable) BundleCompat.getParcelable(bundle, GsRoute.PRODUCT_DETAIL_KEY, DetailedInstrumentEntity.class))) == null) {
            throw new IllegalStateException("Invalid arguments");
        }
        this.instrumentDetail = detailedInstrumentEntity;
        String string = bundle.getString("portfolioId");
        if (string == null) {
            throw new IllegalStateException("Invalid arguments");
        }
        this.portfolioId = string;
        this.sideEffectChannel = ChannelKt.Channel$default(-2, null, null, 6, null);
        this.introStateFlow = StateFlowKt.MutableStateFlow(new AboutState(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13215getCertificateSellPageIntroTitleJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13214getCertificateSellPageIntroMarkdownJxLJQgU(), new MfSParam[0]), new SharedComposable.CallToActionUI(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13212getCertificateSellPageIntroCtaBookACallJxLJQgU(), new MfSParam[0]), ButtonSimpleStyle.Primary.INSTANCE, true, new Function0() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellAboutViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit introStateFlow$lambda$0;
                introStateFlow$lambda$0 = ProductSellAboutViewModel.introStateFlow$lambda$0(ProductSellAboutViewModel.this);
                return introStateFlow$lambda$0;
            }
        }), new SharedComposable.CallToActionUI(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13213getCertificateSellPageIntroCtaContinueJxLJQgU(), new MfSParam[0]), ButtonSimpleStyle.Secondary.INSTANCE, true, new Function0() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellAboutViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit introStateFlow$lambda$1;
                introStateFlow$lambda$1 = ProductSellAboutViewModel.introStateFlow$lambda$1(ProductSellAboutViewModel.this);
                return introStateFlow$lambda$1;
            }
        }), true));
        MutableStateFlow<AboutState> MutableStateFlow = StateFlowKt.MutableStateFlow(new AboutState(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13220getCertificateSellPagePreSellTitleJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13219getCertificateSellPagePreSellMarkdownJxLJQgU(), new MfSParam[0]), new SharedComposable.CallToActionUI(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13218getCertificateSellPagePreSellCtaContinueJxLJQgU(), new MfSParam[0]), ButtonSimpleStyle.Primary.INSTANCE, false, new Function0() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellAboutViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit _confirmationState$lambda$2;
                _confirmationState$lambda$2 = ProductSellAboutViewModel._confirmationState$lambda$2(ProductSellAboutViewModel.this);
                return _confirmationState$lambda$2;
            }
        }), new SharedComposable.CallToActionUI(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13217getCertificateSellPagePreSellCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimpleStyle.Secondary.INSTANCE, true, new Function0() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellAboutViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit _confirmationState$lambda$3;
                _confirmationState$lambda$3 = ProductSellAboutViewModel._confirmationState$lambda$3(ProductSellAboutViewModel.this);
                return _confirmationState$lambda$3;
            }
        }), false));
        this._confirmationState = MutableStateFlow;
        this.confirmationState = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final Flow<SideEffect> getSideEffectFlow() {
        return FlowKt.receiveAsFlow(this.sideEffectChannel);
    }

    public final StateFlow<AboutState> getIntroStateFlow() {
        return this.introStateFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit introStateFlow$lambda$0(ProductSellAboutViewModel productSellAboutViewModel) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(productSellAboutViewModel), null, null, new ProductSellAboutViewModel$introStateFlow$1$1(productSellAboutViewModel, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit introStateFlow$lambda$1(ProductSellAboutViewModel productSellAboutViewModel) {
        NavigationFlow.goToRoute$default(productSellAboutViewModel.navigationFlow, new GsRoute.ProductSellConfirmation(productSellAboutViewModel.instrumentDetail, productSellAboutViewModel.portfolioId), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _confirmationState$lambda$2(ProductSellAboutViewModel productSellAboutViewModel) {
        NavigationFlow.goToRoute$default(productSellAboutViewModel.navigationFlow, new GsRoute.ProductSell(productSellAboutViewModel.instrumentDetail, productSellAboutViewModel.portfolioId), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _confirmationState$lambda$3(ProductSellAboutViewModel productSellAboutViewModel) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(productSellAboutViewModel), null, null, new ProductSellAboutViewModel$_confirmationState$2$1(productSellAboutViewModel, null), 3, null);
        return Unit.INSTANCE;
    }

    public final StateFlow<AboutState> getConfirmationState() {
        return this.confirmationState;
    }

    public final void onChangeConfirmationCheckbox(boolean checked) {
        MutableStateFlow<AboutState> mutableStateFlow = this._confirmationState;
        while (true) {
            AboutState value = mutableStateFlow.getValue();
            AboutState aboutState = value;
            boolean z = checked;
            if (mutableStateFlow.compareAndSet(value, AboutState.copy$default(aboutState, null, null, SharedComposable.CallToActionUI.copy$default(aboutState.getPrimaryCta(), null, null, z, null, 11, null), null, z, 11, null))) {
                return;
            } else {
                checked = z;
            }
        }
    }

    /* compiled from: ProductSellAboutViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/about/ProductSellAboutViewModel$SideEffect;", "", "None", "Finish", "BookACall", "Lcom/moneyfarm/sections/certificates/sell/about/ProductSellAboutViewModel$SideEffect$BookACall;", "Lcom/moneyfarm/sections/certificates/sell/about/ProductSellAboutViewModel$SideEffect$Finish;", "Lcom/moneyfarm/sections/certificates/sell/about/ProductSellAboutViewModel$SideEffect$None;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface SideEffect {

        /* compiled from: ProductSellAboutViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/about/ProductSellAboutViewModel$SideEffect$None;", "Lcom/moneyfarm/sections/certificates/sell/about/ProductSellAboutViewModel$SideEffect;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class None implements SideEffect {
            public static final int $stable = 0;
            public static final None INSTANCE = new None();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof None)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 549157634;
            }

            public String toString() {
                return "None";
            }

            private None() {
            }
        }

        /* compiled from: ProductSellAboutViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/about/ProductSellAboutViewModel$SideEffect$Finish;", "Lcom/moneyfarm/sections/certificates/sell/about/ProductSellAboutViewModel$SideEffect;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Finish implements SideEffect {
            public static final int $stable = 0;
            public static final Finish INSTANCE = new Finish();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Finish)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -775057955;
            }

            public String toString() {
                return "Finish";
            }

            private Finish() {
            }
        }

        /* compiled from: ProductSellAboutViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/about/ProductSellAboutViewModel$SideEffect$BookACall;", "Lcom/moneyfarm/sections/certificates/sell/about/ProductSellAboutViewModel$SideEffect;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class BookACall implements SideEffect {
            public static final int $stable = 0;
            public static final BookACall INSTANCE = new BookACall();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BookACall)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1397036908;
            }

            public String toString() {
                return "BookACall";
            }

            private BookACall() {
            }
        }
    }
}
