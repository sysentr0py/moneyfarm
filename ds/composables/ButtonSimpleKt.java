package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ButtonDefaults;
import androidx.compose.material.ButtonKt;
import androidx.compose.material.InteractiveComponentSizeKt;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.ButtonSimpleSize;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.models.ButtonIcon;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import com.rudderstack.android.sdk.core.ReportManager;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.protocol.Device;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ButtonSimple.kt */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u001ao\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\r\u0010\u001a\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001b\u001a\r\u0010\u001c\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001b\u001a\r\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001b\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001b\u001a#\u0010\u001f\u001a\u00020\u00012\u0014\b\u0001\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0!H\u0001¢\u0006\u0002\u0010\"\u001a\r\u0010#\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001b\u001a\r\u0010$\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001b\u001a\r\u0010%\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001b\"\u000e\u0010\u0019\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {ButtonSimpleKt.PREVIEW_GROUP_NAME, "", "label", "", "modifier", "Landroidx/compose/ui/Modifier;", "style", "Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;", RRWebVideoEvent.JsonKeys.SIZE, "Lcom/moneyfarm/ds/composables/ButtonSimpleSize;", "icon", "Lcom/moneyfarm/ds/composables/models/ButtonIcon;", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "isLoading", "onClickAction", "Lkotlin/Function0;", "ButtonSimple-SIJ1_Z0", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;Lcom/moneyfarm/ds/composables/ButtonSimpleSize;Lcom/moneyfarm/ds/composables/models/ButtonIcon;Landroidx/compose/ui/text/style/TextAlign;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", Device.JsonKeys.MODEL, "Lcom/moneyfarm/ds/composables/models/ButtonSimpleModel;", "ButtonSimple-aezQfng", "(Lcom/moneyfarm/ds/composables/models/ButtonSimpleModel;Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "PREVIEW_GROUP_NAME", "ButtonSimpleDefaultPreview", "(Landroidx/compose/runtime/Composer;I)V", "ButtonSimpleDefaultDisabledPreview", "ButtonSimpleSecondaryDisabledPreview", "ButtonSimpleSecondaryPreview", "ButtonSimplePreview", "args", "Lkotlin/Pair;", "(Lkotlin/Pair;Landroidx/compose/runtime/Composer;I)V", "ButtonSimpleIconLeftPreview", "ButtonSimpleIconRightPreview", "ButtonSimpleLoadingPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ButtonSimpleKt {
    private static final String PREVIEW_GROUP_NAME = "ButtonSimple";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonSimpleDefaultDisabledPreview$lambda$11(int i, Composer composer, int i2) {
        ButtonSimpleDefaultDisabledPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonSimpleDefaultPreview$lambda$10(int i, Composer composer, int i2) {
        ButtonSimpleDefaultPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonSimpleIconLeftPreview$lambda$18(int i, Composer composer, int i2) {
        ButtonSimpleIconLeftPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonSimpleIconRightPreview$lambda$19(int i, Composer composer, int i2) {
        ButtonSimpleIconRightPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonSimpleLoadingPreview$lambda$20(int i, Composer composer, int i2) {
        ButtonSimpleLoadingPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonSimplePreview$lambda$17(Pair pair, int i, Composer composer, int i2) {
        ButtonSimplePreview(pair, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonSimpleSecondaryDisabledPreview$lambda$12(int i, Composer composer, int i2) {
        ButtonSimpleSecondaryDisabledPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonSimpleSecondaryPreview$lambda$13(int i, Composer composer, int i2) {
        ButtonSimpleSecondaryPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonSimple_SIJ1_Z0$lambda$8(String str, Modifier modifier, ButtonSimpleStyle buttonSimpleStyle, ButtonSimpleSize buttonSimpleSize, ButtonIcon buttonIcon, TextAlign textAlign, boolean z, boolean z2, Function0 function0, int i, int i2, Composer composer, int i3) {
        m11400ButtonSimpleSIJ1_Z0(str, modifier, buttonSimpleStyle, buttonSimpleSize, buttonIcon, textAlign, z, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonSimple_aezQfng$lambda$9(ButtonSimpleModel buttonSimpleModel, TextAlign textAlign, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m11401ButtonSimpleaezQfng(buttonSimpleModel, textAlign, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* renamed from: ButtonSimple-SIJ1_Z0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11400ButtonSimpleSIJ1_Z0(final String label, Modifier modifier, ButtonSimpleStyle buttonSimpleStyle, ButtonSimpleSize buttonSimpleSize, ButtonIcon buttonIcon, TextAlign textAlign, boolean z, boolean z2, final Function0<Unit> onClickAction, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        final ButtonSimpleSize buttonSimpleSize2;
        final ButtonIcon buttonIcon2;
        final TextAlign textAlign2;
        final boolean z3;
        final boolean z4;
        Composer composer2;
        final Modifier modifier3;
        final ButtonSimpleStyle buttonSimpleStyle2;
        ScopeUpdateScope endRestartGroup;
        int i11;
        final TextAlign textAlign3;
        TextStyle buttonSmall;
        float m12346getXsD9Ej5fM;
        float m12346getXsD9Ej5fM2;
        ButtonSimpleSize buttonSimpleSize3;
        TextStyle textStyle;
        long m6139getTransparent0d7_KjU;
        long m6139getTransparent0d7_KjU2;
        long m12545getLight0d7_KjU;
        long j;
        TextDecoration textDecoration;
        long m12587getRegular0d7_KjU;
        final BorderStroke borderStroke;
        long j2;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(onClickAction, "onClickAction");
        Composer startRestartGroup = composer.startRestartGroup(572530255);
        ComposerKt.sourceInformation(startRestartGroup, "C(ButtonSimple)N(label,modifier,style,size,icon,textAlign:c#ui.text.style.TextAlign,enabled,isLoading,onClickAction)118@4826L2465,116@4727L2564:ButtonSimple.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(label) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= (i & 512) == 0 ? startRestartGroup.changed(buttonSimpleStyle) : startRestartGroup.changedInstance(buttonSimpleStyle) ? 256 : 128;
            }
            i5 = i2 & 8;
            if (i5 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                i3 |= (i & 4096) == 0 ? startRestartGroup.changed(buttonSimpleSize) : startRestartGroup.changedInstance(buttonSimpleSize) ? 2048 : 1024;
            }
            i6 = i2 & 16;
            if (i6 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                i3 |= (32768 & i) == 0 ? startRestartGroup.changed(buttonIcon) : startRestartGroup.changedInstance(buttonIcon) ? 16384 : 8192;
            }
            i7 = i2 & 32;
            if (i7 == 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                i3 |= startRestartGroup.changed(textAlign) ? 131072 : 65536;
            }
            i8 = i2 & 64;
            if (i8 == 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                i3 |= startRestartGroup.changed(z) ? 1048576 : 524288;
            }
            i9 = i2 & 128;
            if (i9 == 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                i10 = i9;
                i3 |= startRestartGroup.changed(z2) ? 8388608 : 4194304;
                if ((i & 100663296) == 0) {
                    i3 |= startRestartGroup.changedInstance(onClickAction) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                }
                if (!startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    buttonSimpleSize2 = buttonSimpleSize;
                    buttonIcon2 = buttonIcon;
                    textAlign2 = textAlign;
                    z3 = z;
                    z4 = z2;
                    composer2 = startRestartGroup;
                    modifier3 = modifier2;
                    buttonSimpleStyle2 = buttonSimpleStyle;
                } else {
                    final Modifier modifier4 = i12 != 0 ? Modifier.INSTANCE : modifier2;
                    ButtonSimpleStyle.Primary primary = i4 != 0 ? ButtonSimpleStyle.Primary.INSTANCE : buttonSimpleStyle;
                    ButtonSimpleSize.Default r1 = i5 != 0 ? ButtonSimpleSize.Default.INSTANCE : buttonSimpleSize;
                    final ButtonIcon buttonIcon3 = i6 != 0 ? null : buttonIcon;
                    if (i7 != 0) {
                        i11 = i8;
                        textAlign3 = null;
                    } else {
                        i11 = i8;
                        textAlign3 = textAlign;
                    }
                    boolean z5 = i11 != 0 ? true : z;
                    final boolean z6 = i10 != 0 ? false : z2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(572530255, i3, -1, "com.moneyfarm.ds.composables.ButtonSimple (ButtonSimple.kt:59)");
                    }
                    if (Intrinsics.areEqual(r1, ButtonSimpleSize.Default.INSTANCE)) {
                        startRestartGroup.startReplaceGroup(934402951);
                        ComposerKt.sourceInformation(startRestartGroup, "70@2612L10");
                        buttonSmall = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getButton();
                        m12346getXsD9Ej5fM = Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM();
                        m12346getXsD9Ej5fM2 = Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM();
                        startRestartGroup.endReplaceGroup();
                    } else {
                        if (!Intrinsics.areEqual(r1, ButtonSimpleSize.Small.INSTANCE)) {
                            startRestartGroup.startReplaceGroup(445782698);
                            startRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        startRestartGroup.startReplaceGroup(934609504);
                        ComposerKt.sourceInformation(startRestartGroup, "76@2820L10");
                        buttonSmall = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getButtonSmall();
                        m12346getXsD9Ej5fM = Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM();
                        m12346getXsD9Ej5fM2 = Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM();
                        startRestartGroup.endReplaceGroup();
                    }
                    if (Intrinsics.areEqual(primary, ButtonSimpleStyle.Link.INSTANCE)) {
                        startRestartGroup.startReplaceGroup(934851552);
                        ComposerKt.sourceInformation(startRestartGroup, "");
                        m6139getTransparent0d7_KjU = Color.INSTANCE.m6139getTransparent0d7_KjU();
                        m6139getTransparent0d7_KjU2 = Color.INSTANCE.m6139getTransparent0d7_KjU();
                        if (z5) {
                            startRestartGroup.startReplaceGroup(445804150);
                            ComposerKt.sourceInformation(startRestartGroup, "85@3176L6");
                            j = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getAccent().getBase().getSecondary().m12367getRegular0d7_KjU();
                        } else {
                            startRestartGroup.startReplaceGroup(445805972);
                            ComposerKt.sourceInformation(startRestartGroup, "85@3233L6");
                            j = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getAccent().getBase().getSecondary().m12366getLight0d7_KjU();
                        }
                        startRestartGroup.endReplaceGroup();
                        TextDecoration underline = TextDecoration.INSTANCE.getUnderline();
                        startRestartGroup.endReplaceGroup();
                        buttonSimpleSize3 = r1;
                        textStyle = buttonSmall;
                        textDecoration = underline;
                    } else {
                        if (Intrinsics.areEqual(primary, ButtonSimpleStyle.Primary.INSTANCE)) {
                            startRestartGroup.startReplaceGroup(935225846);
                            ComposerKt.sourceInformation(startRestartGroup, "91@3443L6,92@3532L6,93@3606L6");
                            long m12391getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getAccent().getToken().getPrimary().m12391getRegular0d7_KjU();
                            m6139getTransparent0d7_KjU2 = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12587getRegular0d7_KjU();
                            j = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getAccent().getOnToken().getPrimary().m12375getRegular0d7_KjU();
                            startRestartGroup.endReplaceGroup();
                            buttonSimpleSize3 = r1;
                            textStyle = buttonSmall;
                            j2 = m12391getRegular0d7_KjU;
                            borderStroke = null;
                        } else if (Intrinsics.areEqual(primary, ButtonSimpleStyle.Secondary.INSTANCE)) {
                            startRestartGroup.startReplaceGroup(935585074);
                            ComposerKt.sourceInformation(startRestartGroup, "");
                            long m6139getTransparent0d7_KjU3 = Color.INSTANCE.m6139getTransparent0d7_KjU();
                            m6139getTransparent0d7_KjU2 = Color.INSTANCE.m6139getTransparent0d7_KjU();
                            if (z5) {
                                startRestartGroup.startReplaceGroup(445827638);
                                ComposerKt.sourceInformation(startRestartGroup, "101@3912L6");
                                j = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU();
                            } else {
                                startRestartGroup.startReplaceGroup(445829398);
                                ComposerKt.sourceInformation(startRestartGroup, "101@3967L6");
                                j = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12587getRegular0d7_KjU();
                            }
                            startRestartGroup.endReplaceGroup();
                            float m8848constructorimpl = Dp.m8848constructorimpl(2);
                            if (z5) {
                                startRestartGroup.startReplaceGroup(445833781);
                                ComposerKt.sourceInformation(startRestartGroup, "103@4104L6");
                                buttonSimpleSize3 = r1;
                                m12587getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getAccent().getBase().getPrimary().m12360getStrong0d7_KjU();
                            } else {
                                buttonSimpleSize3 = r1;
                                startRestartGroup.startReplaceGroup(445835510);
                                ComposerKt.sourceInformation(startRestartGroup, "103@4158L6");
                                m12587getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12587getRegular0d7_KjU();
                            }
                            startRestartGroup.endReplaceGroup();
                            textStyle = buttonSmall;
                            BorderStroke m676BorderStrokecXLIe8U = BorderStrokeKt.m676BorderStrokecXLIe8U(m8848constructorimpl, m12587getRegular0d7_KjU);
                            startRestartGroup.endReplaceGroup();
                            borderStroke = m676BorderStrokecXLIe8U;
                            j2 = m6139getTransparent0d7_KjU3;
                        } else {
                            buttonSimpleSize3 = r1;
                            textStyle = buttonSmall;
                            if (!Intrinsics.areEqual(primary, ButtonSimpleStyle.LinkNegative.INSTANCE)) {
                                startRestartGroup.startReplaceGroup(445798229);
                                startRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            startRestartGroup.startReplaceGroup(936071185);
                            ComposerKt.sourceInformation(startRestartGroup, "");
                            m6139getTransparent0d7_KjU = Color.INSTANCE.m6139getTransparent0d7_KjU();
                            m6139getTransparent0d7_KjU2 = Color.INSTANCE.m6139getTransparent0d7_KjU();
                            if (z5) {
                                startRestartGroup.startReplaceGroup(445843733);
                                ComposerKt.sourceInformation(startRestartGroup, "109@4405L6");
                                m12545getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getNegative().m12548getStrong0d7_KjU();
                            } else {
                                startRestartGroup.startReplaceGroup(445845780);
                                ComposerKt.sourceInformation(startRestartGroup, "109@4469L6");
                                m12545getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getNegative().m12545getLight0d7_KjU();
                            }
                            startRestartGroup.endReplaceGroup();
                            j = m12545getLight0d7_KjU;
                            TextDecoration underline2 = TextDecoration.INSTANCE.getUnderline();
                            startRestartGroup.endReplaceGroup();
                            textDecoration = underline2;
                        }
                        textDecoration = null;
                        ButtonSimpleStyle buttonSimpleStyle3 = primary;
                        final long j3 = j2;
                        final TextStyle textStyle2 = textStyle;
                        z3 = z5;
                        final float f = m12346getXsD9Ej5fM2;
                        ButtonSimpleSize buttonSimpleSize4 = buttonSimpleSize3;
                        final long j4 = m6139getTransparent0d7_KjU2;
                        final TextDecoration textDecoration2 = textDecoration;
                        final float f2 = m12346getXsD9Ej5fM;
                        final long j5 = j;
                        CompositionLocalKt.CompositionLocalProvider(InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentEnforcement().provides(false), ComposableLambdaKt.rememberComposableLambda(-461098225, true, new Function2() { // from class: com.moneyfarm.ds.composables.ButtonSimpleKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit ButtonSimple_SIJ1_Z0$lambda$7;
                                ButtonSimple_SIJ1_Z0$lambda$7 = ButtonSimpleKt.ButtonSimple_SIJ1_Z0$lambda$7(j3, j4, onClickAction, modifier4, z3, borderStroke, f, f2, z6, buttonIcon3, label, j5, textDecoration2, textAlign3, textStyle2, (Composer) obj, ((Integer) obj2).intValue());
                                return ButtonSimple_SIJ1_Z0$lambda$7;
                            }
                        }, startRestartGroup, 54), startRestartGroup, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer2 = startRestartGroup;
                        modifier3 = modifier4;
                        z4 = z6;
                        buttonIcon2 = buttonIcon3;
                        textAlign2 = textAlign3;
                        buttonSimpleSize2 = buttonSimpleSize4;
                        buttonSimpleStyle2 = buttonSimpleStyle3;
                    }
                    j2 = m6139getTransparent0d7_KjU;
                    borderStroke = null;
                    ButtonSimpleStyle buttonSimpleStyle32 = primary;
                    final long j32 = j2;
                    final TextStyle textStyle22 = textStyle;
                    z3 = z5;
                    final float f3 = m12346getXsD9Ej5fM2;
                    ButtonSimpleSize buttonSimpleSize42 = buttonSimpleSize3;
                    final long j42 = m6139getTransparent0d7_KjU2;
                    final TextDecoration textDecoration22 = textDecoration;
                    final float f22 = m12346getXsD9Ej5fM;
                    final long j52 = j;
                    CompositionLocalKt.CompositionLocalProvider(InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentEnforcement().provides(false), ComposableLambdaKt.rememberComposableLambda(-461098225, true, new Function2() { // from class: com.moneyfarm.ds.composables.ButtonSimpleKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit ButtonSimple_SIJ1_Z0$lambda$7;
                            ButtonSimple_SIJ1_Z0$lambda$7 = ButtonSimpleKt.ButtonSimple_SIJ1_Z0$lambda$7(j32, j42, onClickAction, modifier4, z3, borderStroke, f3, f22, z6, buttonIcon3, label, j52, textDecoration22, textAlign3, textStyle22, (Composer) obj, ((Integer) obj2).intValue());
                            return ButtonSimple_SIJ1_Z0$lambda$7;
                        }
                    }, startRestartGroup, 54), startRestartGroup, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    composer2 = startRestartGroup;
                    modifier3 = modifier4;
                    z4 = z6;
                    buttonIcon2 = buttonIcon3;
                    textAlign2 = textAlign3;
                    buttonSimpleSize2 = buttonSimpleSize42;
                    buttonSimpleStyle2 = buttonSimpleStyle32;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ButtonSimpleKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit ButtonSimple_SIJ1_Z0$lambda$8;
                            ButtonSimple_SIJ1_Z0$lambda$8 = ButtonSimpleKt.ButtonSimple_SIJ1_Z0$lambda$8(label, modifier3, buttonSimpleStyle2, buttonSimpleSize2, buttonIcon2, textAlign2, z3, z4, onClickAction, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return ButtonSimple_SIJ1_Z0$lambda$8;
                        }
                    });
                    return;
                }
                return;
            }
            i10 = i9;
            if ((i & 100663296) == 0) {
            }
            if (!startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        i7 = i2 & 32;
        if (i7 == 0) {
        }
        i8 = i2 & 64;
        if (i8 == 0) {
        }
        i9 = i2 & 128;
        if (i9 == 0) {
        }
        i10 = i9;
        if ((i & 100663296) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonSimple_SIJ1_Z0$lambda$7(long j, long j2, Function0 function0, Modifier modifier, boolean z, BorderStroke borderStroke, final float f, final float f2, final boolean z2, final ButtonIcon buttonIcon, final String str, final long j3, final TextDecoration textDecoration, final TextAlign textAlign, final TextStyle textStyle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C123@4981L144,130@5241L2044,119@4836L2449:ButtonSimple.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-461098225, i, -1, "com.moneyfarm.ds.composables.ButtonSimple.<anonymous> (ButtonSimple.kt:119)");
            }
            ButtonKt.Button(function0, modifier, z, null, null, null, borderStroke, ButtonDefaults.INSTANCE.m2302buttonColorsro_MJ88(j, 0L, j2, 0L, composer, ButtonDefaults.$stable << 12, 10), PaddingKt.m1216PaddingValuesYgX7TsA$default(0.0f, 0.0f, 3, null), ComposableLambdaKt.rememberComposableLambda(358422271, true, new Function3() { // from class: com.moneyfarm.ds.composables.ButtonSimpleKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ButtonSimple_SIJ1_Z0$lambda$7$lambda$6;
                    ButtonSimple_SIJ1_Z0$lambda$7$lambda$6 = ButtonSimpleKt.ButtonSimple_SIJ1_Z0$lambda$7$lambda$6(f, f2, z2, buttonIcon, str, j3, textDecoration, textAlign, textStyle, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ButtonSimple_SIJ1_Z0$lambda$7$lambda$6;
                }
            }, composer, 54), composer, 905994240, 40);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonSimple_SIJ1_Z0$lambda$7$lambda$6(float f, float f2, boolean z, ButtonIcon buttonIcon, String str, long j, TextDecoration textDecoration, TextAlign textAlign, TextStyle textStyle, RowScope Button, Composer composer, int i) {
        ButtonIcon buttonIcon2 = buttonIcon;
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C131@5255L2020:ButtonSimple.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(358422271, i, -1, "com.moneyfarm.ds.composables.ButtonSimple.<anonymous>.<anonymous> (ButtonSimple.kt:131)");
            }
            Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(Modifier.INSTANCE, f, f2);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1222paddingVpY3zN4);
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
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1374311143, "C:ButtonSimple.kt#o4hur0");
            if (!z) {
                composer.startReplaceGroup(1375118382);
                ComposerKt.sourceInformation(composer, "160@6658L254");
                ButtonIcon buttonIcon3 = buttonIcon2 instanceof ButtonIcon.Left ? buttonIcon2 : null;
                IconInterface icon = buttonIcon3 != null ? buttonIcon3.getIcon() : null;
                if (icon == null) {
                    composer.startReplaceGroup(1375163424);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(1375163425);
                    ComposerKt.sourceInformation(composer, "*154@6405L210");
                    UniconKt.m12227UniconfWhpE4E(icon, str, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 11, null), 0L, false, 0, composer, 384, 56);
                    composer.endReplaceGroup();
                }
                TextKt.m2626Text4IGK_g(str, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, textDecoration, textAlign, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer, 0, 0, 64762);
                if (!(buttonIcon2 instanceof ButtonIcon.Right)) {
                    buttonIcon2 = null;
                }
                IconInterface icon2 = buttonIcon2 != null ? buttonIcon2.getIcon() : null;
                if (icon2 == null) {
                    composer.startReplaceGroup(1375762654);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(1375762655);
                    ComposerKt.sourceInformation(composer, "*168@7009L212");
                    UniconKt.m12227UniconfWhpE4E(icon2, str, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null), 0L, false, 0, composer, 384, 56);
                    composer.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1374295828);
                ComposerKt.sourceInformation(composer, "136@5505L779");
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
                Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -890878158, "C137@5535L384,145@5944L318:ButtonSimple.kt#o4hur0");
                TextKt.m2626Text4IGK_g(str, AlphaKt.alpha(Modifier.INSTANCE, 0.0f), j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, textDecoration, textAlign, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer, 48, 0, 64760);
                ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(boxScopeInstance.align(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), Alignment.INSTANCE.getCenter()), j, Dp.m8848constructorimpl(1.5f), 0L, StrokeCap.INSTANCE.m6475getRoundKaPHkGw(), composer, 384, 8);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            }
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x004b  */
    /* renamed from: ButtonSimple-aezQfng, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11401ButtonSimpleaezQfng(final ButtonSimpleModel model, TextAlign textAlign, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        TextAlign textAlign2;
        int i4;
        Modifier modifier2;
        final TextAlign textAlign3;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(model, "model");
        Composer startRestartGroup = composer.startRestartGroup(-1472596454);
        ComposerKt.sourceInformation(startRestartGroup, "C(ButtonSimple)N(model,textAlign:c#ui.text.style.TextAlign,modifier)181@7413L226:ButtonSimple.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(model) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            textAlign2 = textAlign;
            i3 |= startRestartGroup.changed(textAlign2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
                if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    textAlign3 = textAlign2;
                    modifier3 = modifier2;
                } else {
                    TextAlign textAlign4 = i5 != 0 ? null : textAlign2;
                    Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1472596454, i3, -1, "com.moneyfarm.ds.composables.ButtonSimple (ButtonSimple.kt:181)");
                    }
                    m11400ButtonSimpleSIJ1_Z0(model.getLabel(), modifier4, model.getStyle(), model.getSize(), model.getIcon(), textAlign4, model.getEnabled(), false, model.getOnClick(), startRestartGroup, ((i3 >> 3) & b.p) | ((i3 << 12) & 458752), 128);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    textAlign3 = textAlign4;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ButtonSimpleKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit ButtonSimple_aezQfng$lambda$9;
                            ButtonSimple_aezQfng$lambda$9 = ButtonSimpleKt.ButtonSimple_aezQfng$lambda$9(ButtonSimpleModel.this, textAlign3, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return ButtonSimple_aezQfng$lambda$9;
                        }
                    });
                    return;
                }
                return;
            }
            modifier2 = modifier;
            if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        textAlign2 = textAlign;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        modifier2 = modifier;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    public static final void ButtonSimpleDefaultPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-829038509);
        ComposerKt.sourceInformation(startRestartGroup, "C(ButtonSimpleDefaultPreview)226@8925L101:ButtonSimple.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-829038509, i, -1, "com.moneyfarm.ds.composables.ButtonSimpleDefaultPreview (ButtonSimple.kt:225)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ButtonSimpleKt.INSTANCE.getLambda$561248975$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ButtonSimpleKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ButtonSimpleDefaultPreview$lambda$10;
                    ButtonSimpleDefaultPreview$lambda$10 = ButtonSimpleKt.ButtonSimpleDefaultPreview$lambda$10(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ButtonSimpleDefaultPreview$lambda$10;
                }
            });
        }
    }

    public static final void ButtonSimpleDefaultDisabledPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-51459273);
        ComposerKt.sourceInformation(startRestartGroup, "C(ButtonSimpleDefaultDisabledPreview)238@9214L153:ButtonSimple.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-51459273, i, -1, "com.moneyfarm.ds.composables.ButtonSimpleDefaultDisabledPreview (ButtonSimple.kt:237)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ButtonSimpleKt.INSTANCE.getLambda$1446554035$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ButtonSimpleKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ButtonSimpleDefaultDisabledPreview$lambda$11;
                    ButtonSimpleDefaultDisabledPreview$lambda$11 = ButtonSimpleKt.ButtonSimpleDefaultDisabledPreview$lambda$11(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ButtonSimpleDefaultDisabledPreview$lambda$11;
                }
            });
        }
    }

    public static final void ButtonSimpleSecondaryDisabledPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(400387492);
        ComposerKt.sourceInformation(startRestartGroup, "C(ButtonSimpleSecondaryDisabledPreview)250@9557L155:ButtonSimple.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(400387492, i, -1, "com.moneyfarm.ds.composables.ButtonSimpleSecondaryDisabledPreview (ButtonSimple.kt:249)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ButtonSimpleKt.INSTANCE.getLambda$1177132320$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ButtonSimpleKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ButtonSimpleSecondaryDisabledPreview$lambda$12;
                    ButtonSimpleSecondaryDisabledPreview$lambda$12 = ButtonSimpleKt.ButtonSimpleSecondaryDisabledPreview$lambda$12(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ButtonSimpleSecondaryDisabledPreview$lambda$12;
                }
            });
        }
    }

    public static final void ButtonSimpleSecondaryPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1657782336);
        ComposerKt.sourceInformation(startRestartGroup, "C(ButtonSimpleSecondaryPreview)262@9894L154:ButtonSimple.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1657782336, i, -1, "com.moneyfarm.ds.composables.ButtonSimpleSecondaryPreview (ButtonSimple.kt:261)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ButtonSimpleKt.INSTANCE.m11517getLambda$1326339268$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ButtonSimpleKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ButtonSimpleSecondaryPreview$lambda$13;
                    ButtonSimpleSecondaryPreview$lambda$13 = ButtonSimpleKt.ButtonSimpleSecondaryPreview$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ButtonSimpleSecondaryPreview$lambda$13;
                }
            });
        }
    }

    public static final void ButtonSimplePreview(@PreviewParameter(provider = ButtonStyleProvider.class) final Pair<? extends ButtonSimpleStyle, ? extends ButtonSimpleSize> args, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(args, "args");
        Composer startRestartGroup = composer.startRestartGroup(1398805174);
        ComposerKt.sourceInformation(startRestartGroup, "C(ButtonSimplePreview)N(args)275@10358L114,275@10343L129:ButtonSimple.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(args) : startRestartGroup.changedInstance(args) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1398805174, i2, -1, "com.moneyfarm.ds.composables.ButtonSimplePreview (ButtonSimple.kt:273)");
            }
            final ButtonSimpleStyle component1 = args.component1();
            final ButtonSimpleSize component2 = args.component2();
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1779460538, true, new Function2() { // from class: com.moneyfarm.ds.composables.ButtonSimpleKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ButtonSimplePreview$lambda$16;
                    ButtonSimplePreview$lambda$16 = ButtonSimpleKt.ButtonSimplePreview$lambda$16(ButtonSimpleStyle.this, component2, (Composer) obj, ((Integer) obj2).intValue());
                    return ButtonSimplePreview$lambda$16;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ButtonSimpleKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ButtonSimplePreview$lambda$17;
                    ButtonSimplePreview$lambda$17 = ButtonSimpleKt.ButtonSimplePreview$lambda$17(Pair.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ButtonSimplePreview$lambda$17;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonSimplePreview$lambda$16(ButtonSimpleStyle buttonSimpleStyle, ButtonSimpleSize buttonSimpleSize, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C276@10464L2,276@10368L98:ButtonSimple.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1779460538, i, -1, "com.moneyfarm.ds.composables.ButtonSimplePreview.<anonymous> (ButtonSimple.kt:276)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer, 664596604, "CC(remember):ButtonSimple.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ButtonSimpleKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m11400ButtonSimpleSIJ1_Z0("Click me", m1221padding3ABfNKs, buttonSimpleStyle, buttonSimpleSize, null, null, false, false, (Function0) rememberedValue, composer, 100663350, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void ButtonSimpleIconLeftPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-11755856);
        ComposerKt.sourceInformation(startRestartGroup, "C(ButtonSimpleIconLeftPreview)287@10653L154:ButtonSimple.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-11755856, i, -1, "com.moneyfarm.ds.composables.ButtonSimpleIconLeftPreview (ButtonSimple.kt:286)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ButtonSimpleKt.INSTANCE.getLambda$137483188$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ButtonSimpleKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ButtonSimpleIconLeftPreview$lambda$18;
                    ButtonSimpleIconLeftPreview$lambda$18 = ButtonSimpleKt.ButtonSimpleIconLeftPreview$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ButtonSimpleIconLeftPreview$lambda$18;
                }
            });
        }
    }

    public static final void ButtonSimpleIconRightPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(549936561);
        ComposerKt.sourceInformation(startRestartGroup, "C(ButtonSimpleIconRightPreview)299@10989L155:ButtonSimple.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(549936561, i, -1, "com.moneyfarm.ds.composables.ButtonSimpleIconRightPreview (ButtonSimple.kt:298)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ButtonSimpleKt.INSTANCE.getLambda$881379629$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ButtonSimpleKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ButtonSimpleIconRightPreview$lambda$19;
                    ButtonSimpleIconRightPreview$lambda$19 = ButtonSimpleKt.ButtonSimpleIconRightPreview$lambda$19(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ButtonSimpleIconRightPreview$lambda$19;
                }
            });
        }
    }

    public static final void ButtonSimpleLoadingPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-852818056);
        ComposerKt.sourceInformation(startRestartGroup, "C(ButtonSimpleLoadingPreview)311@11324L173:ButtonSimple.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-852818056, i, -1, "com.moneyfarm.ds.composables.ButtonSimpleLoadingPreview (ButtonSimple.kt:310)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ButtonSimpleKt.INSTANCE.getLambda$537469428$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ButtonSimpleKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ButtonSimpleLoadingPreview$lambda$20;
                    ButtonSimpleLoadingPreview$lambda$20 = ButtonSimpleKt.ButtonSimpleLoadingPreview$lambda$20(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ButtonSimpleLoadingPreview$lambda$20;
                }
            });
        }
    }
}
