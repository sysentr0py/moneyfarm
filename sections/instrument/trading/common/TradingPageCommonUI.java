package com.moneyfarm.sections.instrument.trading.common;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.PopUpToBuilder;
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.entities.trading.TradingStatus;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.TradingBreakdownSliceKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.common.TradingBreakdownItemUIModel;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingResultUI;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingPageCommonUI.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bJ\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fJ\n\u0010\u0010\u001a\u00020\u0011*\u00020\u0012J8\u0010\u0019\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u001a*\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001a0\u001e0\u001d2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u0002H\u001a\u0012\u0004\u0012\u00020\u00050\u0014R\"\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014¢\u0006\u0002\b\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingPageCommonUI;", "", "<init>", "()V", "showListEntryInfoSheet", "", "context", "Landroid/content/Context;", "sm", "Lcom/moneyfarm/core/strings/SmithersContext;", "title", "", "description", "buttonLabel", "info", "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "toInstrumentTradingResult", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingResultUI;", "Lcom/moneyfarm/domain/entities/trading/TradingStatus;", "popEntireBackStack", "Lkotlin/Function1;", "Landroidx/navigation/NavOptionsBuilder;", "Lkotlin/ExtensionFunctionType;", "getPopEntireBackStack", "()Lkotlin/jvm/functions/Function1;", "orderBreakdownItems", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/compose/foundation/lazy/LazyListScope;", "items", "", "Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel;", "customActionHandler", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TradingPageCommonUI {
    public static final int $stable = 0;
    public static final TradingPageCommonUI INSTANCE = new TradingPageCommonUI();

    /* compiled from: TradingPageCommonUI.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TradingStatus.values().length];
            try {
                iArr[TradingStatus.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TradingStatus.Pending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TradingStatus.Accepted.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TradingStatus.PartiallyFilled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TradingStatus.Rejected.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TradingStatus.Expired.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TradingStatus.PartiallyFilledExpired.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[TradingStatus.Cancelled.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[TradingStatus.PartiallyFilledCancelled.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[TradingStatus.MissingResource.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[TradingStatus.Unknown.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final Function1<NavOptionsBuilder, Unit> getPopEntireBackStack() {
        return new Function1() { // from class: com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit _get_popEntireBackStack_$lambda$4;
                _get_popEntireBackStack_$lambda$4 = TradingPageCommonUI._get_popEntireBackStack_$lambda$4((NavOptionsBuilder) obj);
                return _get_popEntireBackStack_$lambda$4;
            }
        };
    }

    private TradingPageCommonUI() {
    }

    public static /* synthetic */ void showListEntryInfoSheet$default(TradingPageCommonUI tradingPageCommonUI, Context context, SmithersContext smithersContext, String str, String str2, String str3, int i, Object obj) {
        if ((i & 16) != 0) {
            str3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]);
        }
        tradingPageCommonUI.showListEntryInfoSheet(context, smithersContext, str, str2, str3);
    }

    public final void showListEntryInfoSheet(Context context, SmithersContext sm, String title, String description, String buttonLabel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sm, "sm");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(buttonLabel, "buttonLabel");
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity != null) {
            BottomSheetContent text = new BottomSheetContent(parentFragmentActivity).setHeader(title).setText(description);
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog();
            FragmentManager supportFragmentManager = parentFragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(bottomSheetDialog.showEmpty(supportFragmentManager), text, null, 2, null);
            BottomSheetContent.setButton$default(text, buttonLabel, ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BottomSheetDialog.this.dismiss();
                }
            }, 4, null);
        }
    }

    public final void showListEntryInfoSheet(Context context, SmithersContext sm, TradingInfoModalUIModel info) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sm, "sm");
        Intrinsics.checkNotNullParameter(info, "info");
        showListEntryInfoSheet(context, sm, info.getTitle(), info.getDescription(), info.getButtonTitle());
    }

    public final InstrumentTradingResultUI toInstrumentTradingResult(TradingStatus tradingStatus) {
        Intrinsics.checkNotNullParameter(tradingStatus, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[tradingStatus.ordinal()]) {
            case 1:
                return InstrumentTradingResultUI.Executed;
            case 2:
                return InstrumentTradingResultUI.Pending;
            case 3:
            case 4:
                return InstrumentTradingResultUI.Accepted;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                return InstrumentTradingResultUI.Rejected;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final Unit _get_popEntireBackStack_$lambda$4(NavOptionsBuilder navOptionsBuilder) {
        Intrinsics.checkNotNullParameter(navOptionsBuilder, "<this>");
        navOptionsBuilder.popUpTo(R.id.trading_nav, new Function1() { // from class: com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit _get_popEntireBackStack_$lambda$4$lambda$3;
                _get_popEntireBackStack_$lambda$4$lambda$3 = TradingPageCommonUI._get_popEntireBackStack_$lambda$4$lambda$3((PopUpToBuilder) obj);
                return _get_popEntireBackStack_$lambda$4$lambda$3;
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit _get_popEntireBackStack_$lambda$4$lambda$3(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(true);
        return Unit.INSTANCE;
    }

    public final <T> void orderBreakdownItems(LazyListScope lazyListScope, final List<TradingBreakdownItemUIModel<T>> items, final Function1<? super T, Unit> customActionHandler) {
        Intrinsics.checkNotNullParameter(lazyListScope, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(customActionHandler, "customActionHandler");
        final int i = 0;
        for (T t : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final TradingBreakdownItemUIModel tradingBreakdownItemUIModel = (TradingBreakdownItemUIModel) t;
            if (tradingBreakdownItemUIModel.getDividerVisibility()) {
                LazyListScope.item$default(lazyListScope, null, null, ComposableSingletons$TradingPageCommonUIKt.INSTANCE.m19515getLambda$2055228995$app_playStoreRelease(), 3, null);
            }
            LazyListScope.item$default(lazyListScope, null, null, ComposableLambdaKt.composableLambdaInstance(88497122, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit orderBreakdownItems$lambda$11$lambda$10;
                    orderBreakdownItems$lambda$11$lambda$10 = TradingPageCommonUI.orderBreakdownItems$lambda$11$lambda$10(TradingBreakdownItemUIModel.this, i, items, customActionHandler, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return orderBreakdownItems$lambda$11$lambda$10;
                }
            }), 3, null);
            i = i2;
        }
    }

    public static final Unit orderBreakdownItems$lambda$11$lambda$10(final TradingBreakdownItemUIModel tradingBreakdownItemUIModel, int i, List list, final Function1 function1, LazyItemScope item, Composer composer, int i2) {
        Function0 function0;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C73@2965L7,74@3012L7,77@3080L75,78@3177L69,76@3037L911:TradingPageCommonUI.kt#8diipo");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(88497122, i2, -1, "com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI.orderBreakdownItems.<anonymous>.<anonymous> (TradingPageCommonUI.kt:73)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final Context context = (Context) consume;
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume2;
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-773652951, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit orderBreakdownItems$lambda$11$lambda$10$lambda$5;
                    orderBreakdownItems$lambda$11$lambda$10$lambda$5 = TradingPageCommonUI.orderBreakdownItems$lambda$11$lambda$10$lambda$5(TradingBreakdownItemUIModel.this, (Composer) obj, ((Integer) obj2).intValue());
                    return orderBreakdownItems$lambda$11$lambda$10$lambda$5;
                }
            }, composer, 54);
            ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-41477496, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit orderBreakdownItems$lambda$11$lambda$10$lambda$6;
                    orderBreakdownItems$lambda$11$lambda$10$lambda$6 = TradingPageCommonUI.orderBreakdownItems$lambda$11$lambda$10$lambda$6(TradingBreakdownItemUIModel.this, (Composer) obj, ((Integer) obj2).intValue());
                    return orderBreakdownItems$lambda$11$lambda$10$lambda$6;
                }
            }, composer, 54);
            final TradingBreakdownItemUIModel.InfoAction infoAction = tradingBreakdownItemUIModel.getInfoAction();
            if (infoAction == null) {
                composer.startReplaceGroup(-691770710);
                composer.endReplaceGroup();
                function0 = null;
            } else {
                composer.startReplaceGroup(-691770709);
                ComposerKt.sourceInformation(composer, "*80@3326L417");
                ComposerKt.sourceInformationMarkerStart(composer, -709848459, "CC(remember):TradingPageCommonUI.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(infoAction) | composer.changed(function1) | composer.changedInstance(context) | composer.changedInstance(smithersContext);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit orderBreakdownItems$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                            orderBreakdownItems$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7 = TradingPageCommonUI.orderBreakdownItems$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(TradingBreakdownItemUIModel.InfoAction.this, function1, context, smithersContext);
                            return orderBreakdownItems$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                function0 = (Function0) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            }
            TradingBreakdownSliceKt.TradingBreakdownSlice(rememberComposableLambda, rememberComposableLambda2, null, function0, false, i == CollectionsKt.getLastIndex(list), tradingBreakdownItemUIModel.getDescriptionStyle(), tradingBreakdownItemUIModel.getValueStyle(), composer, 54, 20);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit orderBreakdownItems$lambda$11$lambda$10$lambda$5(TradingBreakdownItemUIModel tradingBreakdownItemUIModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C77@3126L26,77@3082L71:TradingPageCommonUI.kt#8diipo");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-773652951, i, -1, "com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI.orderBreakdownItems.<anonymous>.<anonymous>.<anonymous> (TradingPageCommonUI.kt:77)");
            }
            TextKt.m2626Text4IGK_g(tradingBreakdownItemUIModel.getDescription(), MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, tradingBreakdownItemUIModel.isLoading(), 0L, null, 0L, null, null, composer, 6, 62), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit orderBreakdownItems$lambda$11$lambda$10$lambda$6(TradingBreakdownItemUIModel tradingBreakdownItemUIModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C78@3217L26,78@3179L65:TradingPageCommonUI.kt#8diipo");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-41477496, i, -1, "com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI.orderBreakdownItems.<anonymous>.<anonymous>.<anonymous> (TradingPageCommonUI.kt:78)");
            }
            TextKt.m2626Text4IGK_g(tradingBreakdownItemUIModel.getValue(), MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, tradingBreakdownItemUIModel.isLoading(), 0L, null, 0L, null, null, composer, 6, 62), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit orderBreakdownItems$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(TradingBreakdownItemUIModel.InfoAction infoAction, Function1 function1, Context context, SmithersContext smithersContext) {
        if (infoAction instanceof TradingBreakdownItemUIModel.InfoAction.Custom) {
            function1.invoke(((TradingBreakdownItemUIModel.InfoAction.Custom) infoAction).getAction());
        } else {
            if (!(infoAction instanceof TradingBreakdownItemUIModel.InfoAction.InfoModal)) {
                throw new NoWhenBranchMatchedException();
            }
            INSTANCE.showListEntryInfoSheet(context, smithersContext, ((TradingBreakdownItemUIModel.InfoAction.InfoModal) infoAction).m19529unboximpl());
        }
        return Unit.INSTANCE;
    }
}
