package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.compose.AnimateLottieCompositionAsStateKt;
import com.airbnb.lottie.compose.LottieAnimationKt;
import com.airbnb.lottie.compose.LottieAnimationState;
import com.airbnb.lottie.compose.LottieCompositionResult;
import com.airbnb.lottie.compose.LottieCompositionSpec;
import com.airbnb.lottie.compose.LottieDynamicProperties;
import com.airbnb.lottie.compose.LottieDynamicPropertiesKt;
import com.airbnb.lottie.compose.LottieDynamicProperty;
import com.airbnb.lottie.compose.RememberLottieCompositionKt;
import com.airbnb.lottie.model.KeyPath;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: AnimatedIllustrations.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\r\u0010\u0006\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0007\u001a\r\u0010\b\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0007¨\u0006\t²\u0006\f\u0010\n\u001a\u0004\u0018\u00010\u000bX\u008a\u0084\u0002²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002²\u0006\f\u0010\n\u001a\u0004\u0018\u00010\u000bX\u008a\u0084\u0002²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002"}, d2 = {"AnimatedConfirmation", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "AnimatedError", "AnimatedConfirmationPreview", "(Landroidx/compose/runtime/Composer;I)V", "AnimatedErrorPreview", "designSystem_playStoreRelease", "composition", "Lcom/airbnb/lottie/LottieComposition;", "progress", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AnimatedIllustrationsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedConfirmation$lambda$4(Modifier modifier, int i, int i2, Composer composer, int i3) {
        AnimatedConfirmation(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedConfirmationPreview$lambda$10(int i, Composer composer, int i2) {
        AnimatedConfirmationPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedError$lambda$9(Modifier modifier, int i, int i2, Composer composer, int i3) {
        AnimatedError(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedErrorPreview$lambda$11(int i, Composer composer, int i2) {
        AnimatedErrorPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AnimatedConfirmation(Modifier modifier, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(-1330920927);
        ComposerKt.sourceInformation(startRestartGroup, "C(AnimatedConfirmation)N(modifier)21@918L114,22@1053L44,27@1341L6,32@1582L6,23@1126L523,38@1754L12,35@1654L165:AnimatedIllustrations.kt#o4hur0");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1330920927, i3, -1, "com.moneyfarm.ds.composables.AnimatedConfirmation (AnimatedIllustrations.kt:20)");
            }
            LottieCompositionResult rememberLottieComposition = RememberLottieCompositionKt.rememberLottieComposition(LottieCompositionSpec.RawRes.m10141boximpl(LottieCompositionSpec.RawRes.m10142constructorimpl(R.raw.ic_animated_confirmation)), null, null, null, null, null, startRestartGroup, 0, 62);
            int i5 = i3;
            final LottieAnimationState animateLottieCompositionAsState = AnimateLottieCompositionAsStateKt.animateLottieCompositionAsState(AnimatedConfirmation$lambda$0(rememberLottieComposition), false, false, false, null, 0.0f, 0, null, false, false, startRestartGroup, 0, 1022);
            LottieDynamicProperties rememberLottieDynamicProperties = LottieDynamicPropertiesKt.rememberLottieDynamicProperties(new LottieDynamicProperty[]{new LottieDynamicProperty(LottieProperty.STROKE_COLOR, new KeyPath("Symbol", "Shape 1", "Stroke 1"), Integer.valueOf(ColorKt.m6158toArgb8_81llA(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getPositive().m12558getStrong0d7_KjU()))), new LottieDynamicProperty(LottieProperty.COLOR, new KeyPath("Background", "Shape 1", "Fill 1"), Integer.valueOf(ColorKt.m6158toArgb8_81llA(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getPositive().m12555getLight0d7_KjU())))}, startRestartGroup, LottieDynamicProperty.$stable);
            LottieComposition AnimatedConfirmation$lambda$0 = AnimatedConfirmation$lambda$0(rememberLottieComposition);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 885273101, "CC(remember):AnimatedIllustrations.kt#9igjgp");
            boolean changed = startRestartGroup.changed(animateLottieCompositionAsState);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.AnimatedIllustrationsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float AnimatedConfirmation$lambda$1;
                        AnimatedConfirmation$lambda$1 = AnimatedIllustrationsKt.AnimatedConfirmation$lambda$1(LottieAnimationState.this);
                        return Float.valueOf(AnimatedConfirmation$lambda$1);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier modifier4 = modifier3;
            LottieAnimationKt.LottieAnimation(AnimatedConfirmation$lambda$0, (Function0) rememberedValue, modifier4, false, false, false, false, null, false, rememberLottieDynamicProperties, null, null, false, false, null, null, false, startRestartGroup, ((i5 << 6) & 896) | (LottieDynamicProperties.$stable << 27), 0, 130552);
            startRestartGroup = startRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AnimatedIllustrationsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AnimatedConfirmation$lambda$4;
                    AnimatedConfirmation$lambda$4 = AnimatedIllustrationsKt.AnimatedConfirmation$lambda$4(Modifier.this, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return AnimatedConfirmation$lambda$4;
                }
            });
        }
    }

    private static final LottieComposition AnimatedConfirmation$lambda$0(LottieCompositionResult lottieCompositionResult) {
        return lottieCompositionResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float AnimatedConfirmation$lambda$1(LottieAnimationState lottieAnimationState) {
        return lottieAnimationState.getValue().floatValue();
    }

    public static final void AnimatedError(Modifier modifier, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(-1846045520);
        ComposerKt.sourceInformation(startRestartGroup, "C(AnimatedError)N(modifier)45@1909L107,46@2037L44,51@2318L6,56@2559L6,47@2110L519,62@2734L12,59@2634L165:AnimatedIllustrations.kt#o4hur0");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1846045520, i3, -1, "com.moneyfarm.ds.composables.AnimatedError (AnimatedIllustrations.kt:44)");
            }
            LottieCompositionResult rememberLottieComposition = RememberLottieCompositionKt.rememberLottieComposition(LottieCompositionSpec.RawRes.m10141boximpl(LottieCompositionSpec.RawRes.m10142constructorimpl(R.raw.ic_animated_error)), null, null, null, null, null, startRestartGroup, 0, 62);
            int i5 = i3;
            final LottieAnimationState animateLottieCompositionAsState = AnimateLottieCompositionAsStateKt.animateLottieCompositionAsState(AnimatedError$lambda$5(rememberLottieComposition), false, false, false, null, 0.0f, 0, null, false, false, startRestartGroup, 0, 1022);
            LottieDynamicProperties rememberLottieDynamicProperties = LottieDynamicPropertiesKt.rememberLottieDynamicProperties(new LottieDynamicProperty[]{new LottieDynamicProperty(LottieProperty.COLOR, new KeyPath("Symbol", "Shape 1", "Stroke 1"), Integer.valueOf(ColorKt.m6158toArgb8_81llA(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getNegative().m12548getStrong0d7_KjU()))), new LottieDynamicProperty(LottieProperty.COLOR, new KeyPath("Background", "Shape 1", "Fill 1"), Integer.valueOf(ColorKt.m6158toArgb8_81llA(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getNegative().m12546getLightest0d7_KjU())))}, startRestartGroup, LottieDynamicProperty.$stable);
            LottieComposition AnimatedError$lambda$5 = AnimatedError$lambda$5(rememberLottieComposition);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -228222308, "CC(remember):AnimatedIllustrations.kt#9igjgp");
            boolean changed = startRestartGroup.changed(animateLottieCompositionAsState);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.AnimatedIllustrationsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float AnimatedError$lambda$6;
                        AnimatedError$lambda$6 = AnimatedIllustrationsKt.AnimatedError$lambda$6(LottieAnimationState.this);
                        return Float.valueOf(AnimatedError$lambda$6);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier modifier4 = modifier3;
            LottieAnimationKt.LottieAnimation(AnimatedError$lambda$5, (Function0) rememberedValue, modifier4, false, false, false, false, null, false, rememberLottieDynamicProperties, null, null, false, false, null, null, false, startRestartGroup, ((i5 << 6) & 896) | (LottieDynamicProperties.$stable << 27), 0, 130552);
            startRestartGroup = startRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AnimatedIllustrationsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AnimatedError$lambda$9;
                    AnimatedError$lambda$9 = AnimatedIllustrationsKt.AnimatedError$lambda$9(Modifier.this, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return AnimatedError$lambda$9;
                }
            });
        }
    }

    private static final LottieComposition AnimatedError$lambda$5(LottieCompositionResult lottieCompositionResult) {
        return lottieCompositionResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float AnimatedError$lambda$6(LottieAnimationState lottieAnimationState) {
        return lottieAnimationState.getValue().floatValue();
    }

    public static final void AnimatedConfirmationPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(746342286);
        ComposerKt.sourceInformation(startRestartGroup, "C(AnimatedConfirmationPreview)70@2972L69:AnimatedIllustrations.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(746342286, i, -1, "com.moneyfarm.ds.composables.AnimatedConfirmationPreview (AnimatedIllustrations.kt:70)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$AnimatedIllustrationsKt.INSTANCE.getLambda$1523087114$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AnimatedIllustrationsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AnimatedConfirmationPreview$lambda$10;
                    AnimatedConfirmationPreview$lambda$10 = AnimatedIllustrationsKt.AnimatedConfirmationPreview$lambda$10(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AnimatedConfirmationPreview$lambda$10;
                }
            });
        }
    }

    public static final void AnimatedErrorPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(36988703);
        ComposerKt.sourceInformation(startRestartGroup, "C(AnimatedErrorPreview)79@3205L62:AnimatedIllustrations.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(36988703, i, -1, "com.moneyfarm.ds.composables.AnimatedErrorPreview (AnimatedIllustrations.kt:79)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$AnimatedIllustrationsKt.INSTANCE.getLambda$1721789219$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AnimatedIllustrationsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AnimatedErrorPreview$lambda$11;
                    AnimatedErrorPreview$lambda$11 = AnimatedIllustrationsKt.AnimatedErrorPreview$lambda$11(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AnimatedErrorPreview$lambda$11;
                }
            });
        }
    }
}
