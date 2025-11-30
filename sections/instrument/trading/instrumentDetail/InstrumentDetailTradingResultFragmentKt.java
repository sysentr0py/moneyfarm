package com.moneyfarm.sections.instrument.trading.instrumentDetail;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.ScaffoldKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.compose.LottieAnimatable;
import com.airbnb.lottie.compose.LottieAnimatableKt;
import com.airbnb.lottie.compose.LottieAnimationKt;
import com.airbnb.lottie.compose.LottieCompositionResult;
import com.airbnb.lottie.compose.LottieCompositionSpec;
import com.airbnb.lottie.compose.LottieDynamicProperties;
import com.airbnb.lottie.compose.LottieDynamicProperty;
import com.airbnb.lottie.compose.RememberLottieCompositionKt;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: InstrumentDetailTradingResultFragment.kt */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001ag\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0011H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0015¨\u0006\u0016²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u008a\u0084\u0002"}, d2 = {"InstrumentDetailTradingContent", "", "topBarTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "rawAnimationRes", "", "dynamicProperties", "", "Lcom/moneyfarm/ds/LottieAnimationParam;", "subTitle", "", "caption", "infoText", "buttonText", "buttonStyle", "Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;", "onDoneClick", "Lkotlin/Function0;", "InstrumentDetailTradingContent-YLxRjrI", "(Ljava/lang/String;I[Lcom/moneyfarm/ds/LottieAnimationParam;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PreviewInstrumentDetailTradingContent", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "composition", "Lcom/airbnb/lottie/LottieComposition;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailTradingResultFragmentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailTradingContent_YLxRjrI$lambda$11(String str, int i, LottieAnimationParam[] lottieAnimationParamArr, String str2, String str3, String str4, String str5, ButtonSimpleStyle buttonSimpleStyle, Function0 function0, int i2, Composer composer, int i3) {
        m19588InstrumentDetailTradingContentYLxRjrI(str, i, lottieAnimationParamArr, str2, str3, str4, str5, buttonSimpleStyle, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewInstrumentDetailTradingContent$lambda$12(int i, Composer composer, int i2) {
        PreviewInstrumentDetailTradingContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: InstrumentDetailTradingContent-YLxRjrI, reason: not valid java name */
    public static final void m19588InstrumentDetailTradingContentYLxRjrI(final String str, final int i, final LottieAnimationParam[] lottieAnimationParamArr, final String str2, final String str3, final String str4, final String str5, final ButtonSimpleStyle buttonSimpleStyle, final Function0<Unit> function0, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(787765504);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentDetailTradingContent)N(topBarTitle:com.moneyfarm.i18n.MfSSmithersKey,rawAnimationRes,dynamicProperties,subTitle,caption,infoText,buttonText,buttonStyle,onDoneClick)119@5578L138,125@5718L3222,119@5560L3380:InstrumentDetailTradingResultFragment.kt#s30l2p");
        if ((i2 & 6) == 0) {
            i3 = (startRestartGroup.changed(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= startRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(lottieAnimationParamArr) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= startRestartGroup.changed(str2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= startRestartGroup.changed(str3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= startRestartGroup.changed(str4) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= startRestartGroup.changed(str5) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= startRestartGroup.changedInstance(buttonSimpleStyle) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= startRestartGroup.changedInstance(function0) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if (!startRestartGroup.shouldExecute((38347923 & i3) != 38347922, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(787765504, i3, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingContent (InstrumentDetailTradingResultFragment.kt:118)");
            }
            composer2 = startRestartGroup;
            ScaffoldKt.m2509Scaffold27mzLpw(null, null, ComposableLambdaKt.rememberComposableLambda(-1226861243, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingResultFragmentKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailTradingContent_YLxRjrI$lambda$1;
                    InstrumentDetailTradingContent_YLxRjrI$lambda$1 = InstrumentDetailTradingResultFragmentKt.InstrumentDetailTradingContent_YLxRjrI$lambda$1(str, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailTradingContent_YLxRjrI$lambda$1;
                }
            }, startRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(1657534142, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingResultFragmentKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit InstrumentDetailTradingContent_YLxRjrI$lambda$10;
                    InstrumentDetailTradingContent_YLxRjrI$lambda$10 = InstrumentDetailTradingResultFragmentKt.InstrumentDetailTradingContent_YLxRjrI$lambda$10(i, lottieAnimationParamArr, str2, str3, str4, str5, buttonSimpleStyle, function0, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return InstrumentDetailTradingContent_YLxRjrI$lambda$10;
                }
            }, startRestartGroup, 54), composer2, 384, 12582912, 131067);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingResultFragmentKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailTradingContent_YLxRjrI$lambda$11;
                    InstrumentDetailTradingContent_YLxRjrI$lambda$11 = InstrumentDetailTradingResultFragmentKt.InstrumentDetailTradingContent_YLxRjrI$lambda$11(str, i, lottieAnimationParamArr, str2, str3, str4, str5, buttonSimpleStyle, function0, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailTradingContent_YLxRjrI$lambda$11;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailTradingContent_YLxRjrI$lambda$1(final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C121@5619L81,120@5588L122:InstrumentDetailTradingResultFragment.kt#s30l2p");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1226861243, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingContent.<anonymous> (InstrumentDetailTradingResultFragment.kt:120)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(997679804, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingResultFragmentKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailTradingContent_YLxRjrI$lambda$1$lambda$0;
                    InstrumentDetailTradingContent_YLxRjrI$lambda$1$lambda$0 = InstrumentDetailTradingResultFragmentKt.InstrumentDetailTradingContent_YLxRjrI$lambda$1$lambda$0(str, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailTradingContent_YLxRjrI$lambda$1$lambda$0;
                }
            }, composer, 54), null, null, false, null, null, null, composer, 6, WebSocketProtocol.PAYLOAD_SHORT);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailTradingContent_YLxRjrI$lambda$1$lambda$0(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C122@5656L7,122@5637L49:InstrumentDetailTradingResultFragment.kt#s30l2p");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(997679804, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingContent.<anonymous>.<anonymous> (InstrumentDetailTradingResultFragment.kt:122)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(((SmithersContext) consume).mo10998smithersCeaDx_A(str, new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailTradingContent_YLxRjrI$lambda$10(int i, LottieAnimationParam[] lottieAnimationParamArr, String str, String str2, String str3, String str4, ButtonSimpleStyle buttonSimpleStyle, Function0 function0, PaddingValues it, Composer composer, int i2) {
        Composer composer2;
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)126@5728L3206:InstrumentDetailTradingResultFragment.kt#s30l2p");
        int i3 = (i2 & 6) == 0 ? i2 | (composer.changed(it) ? 4 : 2) : i2;
        if (!composer.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1657534142, i3, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingContent.<anonymous> (InstrumentDetailTradingResultFragment.kt:126)");
            }
            Modifier padding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), it);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, padding);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1871141786, "C133@5978L72,134@6079L26,136@6146L7,137@6184L531,149@6750L304,149@6729L325,165@7356L22,160@7068L373,172@7578L10,174@7681L6,169@7455L269,182@7935L10,184@8038L6,177@7738L341,199@8574L27,200@8614L310:InstrumentDetailTradingResultFragment.kt#s30l2p");
            LottieCompositionResult rememberLottieComposition = RememberLottieCompositionKt.rememberLottieComposition(LottieCompositionSpec.RawRes.m10141boximpl(LottieCompositionSpec.RawRes.m10142constructorimpl(i)), null, null, null, null, null, composer, 0, 62);
            final LottieAnimatable rememberLottieAnimatable = LottieAnimatableKt.rememberLottieAnimatable(composer, 0);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Context context = (Context) consume;
            ComposerKt.sourceInformationMarkerStart(composer, 753100839, "CC(remember):InstrumentDetailTradingResultFragment.kt#9igjgp");
            boolean changed = composer.changed(lottieAnimationParamArr);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                ArrayList arrayList = new ArrayList(lottieAnimationParamArr.length);
                for (LottieAnimationParam lottieAnimationParam : lottieAnimationParamArr) {
                    arrayList.add(new LottieDynamicProperty((PorterDuffColorFilter) LottieProperty.COLOR_FILTER, lottieAnimationParam.getKeyPath(), new PorterDuffColorFilter(ContextCompat.getColor(context, lottieAnimationParam.getColorRes()), PorterDuff.Mode.SRC_ATOP)));
                }
                rememberedValue = new LottieDynamicProperties(arrayList);
                composer.updateRememberedValue(rememberedValue);
            }
            LottieDynamicProperties lottieDynamicProperties = (LottieDynamicProperties) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 753118724, "CC(remember):InstrumentDetailTradingResultFragment.kt#9igjgp");
            boolean changed2 = composer.changed(rememberLottieAnimatable) | composer.changed(rememberLottieComposition);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = (Function2) new InstrumentDetailTradingResultFragmentKt$InstrumentDetailTradingContent$2$1$1$1(rememberLottieAnimatable, rememberLottieComposition, null);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, composer, 6);
            Modifier m1224paddingqDBjuR0 = PaddingKt.m1224paddingqDBjuR0(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(124)), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            LottieComposition InstrumentDetailTradingContent_YLxRjrI$lambda$10$lambda$9$lambda$2 = InstrumentDetailTradingContent_YLxRjrI$lambda$10$lambda$9$lambda$2(rememberLottieComposition);
            ComposerKt.sourceInformationMarkerStart(composer, 753137834, "CC(remember):InstrumentDetailTradingResultFragment.kt#9igjgp");
            boolean changed3 = composer.changed(rememberLottieAnimatable);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingResultFragmentKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float progress;
                        progress = LottieAnimatable.this.getProgress();
                        return Float.valueOf(progress);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LottieAnimationKt.LottieAnimation(InstrumentDetailTradingContent_YLxRjrI$lambda$10$lambda$9$lambda$2, (Function0) rememberedValue3, m1224paddingqDBjuR0, false, false, false, false, null, false, lottieDynamicProperties, null, null, false, false, null, null, false, composer, LottieDynamicProperties.$stable << 27, 0, 130552);
            TextKt.m2626Text4IGK_g(str, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 48, 0, 65016);
            TextKt.m2626Text4IGK_g(str2, PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65016);
            if (str3 == null) {
                composer.startReplaceGroup(1873190884);
                composer.endReplaceGroup();
                composer2 = composer;
            } else {
                composer.startReplaceGroup(1873190885);
                ComposerKt.sourceInformation(composer, "*193@8394L10,194@8455L6,188@8132L414");
                TextKt.m2626Text4IGK_g(str3, SizeKt.fillMaxWidth$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null), 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65016);
                composer2 = composer;
                Unit unit2 = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit3 = Unit.INSTANCE;
            }
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(str4, PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), buttonSimpleStyle, null, null, null, false, false, function0, composer2, 0, 248);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LottieComposition InstrumentDetailTradingContent_YLxRjrI$lambda$10$lambda$9$lambda$2(LottieCompositionResult lottieCompositionResult) {
        return lottieCompositionResult.getValue();
    }

    private static final void PreviewInstrumentDetailTradingContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(152790005);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewInstrumentDetailTradingContent)217@9032L438:InstrumentDetailTradingResultFragment.kt#s30l2p");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(152790005, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.PreviewInstrumentDetailTradingContent (InstrumentDetailTradingResultFragment.kt:216)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$InstrumentDetailTradingResultFragmentKt.INSTANCE.getLambda$2120948338$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.InstrumentDetailTradingResultFragmentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewInstrumentDetailTradingContent$lambda$12;
                    PreviewInstrumentDetailTradingContent$lambda$12 = InstrumentDetailTradingResultFragmentKt.PreviewInstrumentDetailTradingContent$lambda$12(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewInstrumentDetailTradingContent$lambda$12;
                }
            });
        }
    }
}
