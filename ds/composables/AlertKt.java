package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.compose.AnimateLottieCompositionAsStateKt;
import com.airbnb.lottie.compose.LottieAnimationKt;
import com.airbnb.lottie.compose.LottieAnimationState;
import com.airbnb.lottie.compose.LottieCompositionResult;
import com.airbnb.lottie.compose.LottieCompositionSpec;
import com.airbnb.lottie.compose.RememberLottieCompositionKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.LinkSimpleStyle;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Alert.kt */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\u001aK\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001a%\u0010\u000e\u001a\u00020\u00012\u0016\b\u0001\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0010H\u0001¢\u0006\u0002\u0010\u0011¨\u0006\u0012²\u0006\f\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002"}, d2 = {"Alert", "", "title", "", "message", "modifier", "Landroidx/compose/ui/Modifier;", "style", "Lcom/moneyfarm/ds/composables/AlertStyle;", "cta", "Lcom/moneyfarm/ds/composables/AlertCta;", "showBorder", "", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/composables/AlertStyle;Lcom/moneyfarm/ds/composables/AlertCta;ZLandroidx/compose/runtime/Composer;II)V", "AlertErrorPreview", "args", "Lkotlin/Pair;", "(Lkotlin/Pair;Landroidx/compose/runtime/Composer;I)V", "designSystem_playStoreRelease", "composition", "Lcom/airbnb/lottie/LottieComposition;", "progress", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AlertKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Alert$lambda$12(String str, String str2, Modifier modifier, AlertStyle alertStyle, AlertCta alertCta, boolean z, int i, int i2, Composer composer, int i3) {
        Alert(str, str2, modifier, alertStyle, alertCta, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AlertErrorPreview$lambda$14(Pair pair, int i, Composer composer, int i2) {
        AlertErrorPreview(pair, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0857  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x07c1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0747  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x084a  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0830  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Alert(final String str, final String str2, Modifier modifier, AlertStyle alertStyle, AlertCta alertCta, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        int i5;
        AlertCta alertCta2;
        int i6;
        boolean z2;
        final AlertStyle alertStyle2;
        final Modifier modifier3;
        final AlertCta alertCta3;
        final boolean z3;
        ScopeUpdateScope endRestartGroup;
        long m12576getLightest0d7_KjU;
        long m12575getLight0d7_KjU;
        long m12578getStrong0d7_KjU;
        HugeIcons icon;
        Integer num;
        long j;
        long j2;
        long j3;
        boolean z4;
        Modifier modifier4;
        int hashCode;
        Composer m5397constructorimpl;
        RowScopeInstance rowScopeInstance;
        AlertStyle alertStyle3;
        String str3;
        boolean z5;
        AlertCta alertCta4;
        String str4;
        int i7;
        int i8;
        Modifier modifier5;
        int hashCode2;
        Composer m5397constructorimpl2;
        AlertCta alertCta5;
        AlertCta alertCta6;
        AlertStyle.Info info = alertStyle;
        Composer startRestartGroup = composer.startRestartGroup(-1173573064);
        ComposerKt.sourceInformation(startRestartGroup, "C(Alert)N(title,message,modifier,style,cta,showBorder)107@4477L6,105@4411L3130:Alert.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(str2) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                i3 |= (i & 4096) == 0 ? startRestartGroup.changed(info) : startRestartGroup.changedInstance(info) ? 2048 : 1024;
            }
            i5 = i2 & 16;
            if (i5 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                alertCta2 = alertCta;
                i3 |= startRestartGroup.changed(alertCta2) ? 16384 : 8192;
                i6 = i2 & 32;
                if (i6 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((196608 & i) == 0) {
                    z2 = z;
                    i3 |= startRestartGroup.changed(z2) ? 131072 : 65536;
                    if (startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
                        startRestartGroup.skipToGroupEnd();
                        alertStyle2 = info;
                        modifier3 = modifier2;
                        alertCta3 = alertCta2;
                        z3 = z2;
                    } else {
                        Modifier modifier6 = i9 != 0 ? Modifier.INSTANCE : modifier2;
                        if (i4 != 0) {
                            info = AlertStyle.Info.INSTANCE;
                        }
                        AlertCta alertCta7 = i5 != 0 ? null : alertCta2;
                        boolean z6 = i6 != 0 ? false : z2;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1173573064, i3, -1, "com.moneyfarm.ds.composables.Alert (Alert.kt:48)");
                        }
                        if (Intrinsics.areEqual(info, AlertStyle.Error.INSTANCE)) {
                            startRestartGroup.startReplaceGroup(-880979564);
                            ComposerKt.sourceInformation(startRestartGroup, "57@2283L6,58@2370L6,59@2452L6");
                            m12576getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getNegative().m12546getLightest0d7_KjU();
                            m12575getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getNegative().m12545getLight0d7_KjU();
                            m12578getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getNegative().m12548getStrong0d7_KjU();
                            icon = HugeIcons.INSTANCE.getIcon("alert-square");
                            startRestartGroup.endReplaceGroup();
                        } else if (Intrinsics.areEqual(info, AlertStyle.Info.INSTANCE)) {
                            startRestartGroup.startReplaceGroup(-880611718);
                            ComposerKt.sourceInformation(startRestartGroup, "65@2654L6,66@2737L6,67@2815L6");
                            m12576getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getInfo().m12536getLightest0d7_KjU();
                            m12575getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getInfo().m12535getLight0d7_KjU();
                            m12578getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getInfo().m12538getStrong0d7_KjU();
                            icon = HugeIcons.INSTANCE.getIcon("information-circle");
                            startRestartGroup.endReplaceGroup();
                        } else if (Intrinsics.areEqual(info, AlertStyle.Loader.INSTANCE)) {
                            startRestartGroup.startReplaceGroup(-880247840);
                            ComposerKt.sourceInformation(startRestartGroup, "73@3021L6,74@3104L6,75@3182L6");
                            long m12536getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getInfo().m12536getLightest0d7_KjU();
                            long m12535getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getInfo().m12535getLight0d7_KjU();
                            long m12538getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getInfo().m12538getStrong0d7_KjU();
                            Integer valueOf = Integer.valueOf(R.raw.ic_alert_loader);
                            startRestartGroup.endReplaceGroup();
                            num = valueOf;
                            j = m12536getLightest0d7_KjU;
                            j2 = m12535getLight0d7_KjU;
                            j3 = m12538getStrong0d7_KjU;
                            icon = null;
                            startRestartGroup.startReplaceGroup(1772779672);
                            ComposerKt.sourceInformation(startRestartGroup, "");
                            Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(modifier6, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getMedium()), j, null, 2, null);
                            z4 = alertCta7 instanceof AlertCta.FullCard;
                            if (z4) {
                                m646backgroundbw27NRU$default = ClickableKt.m687clickableoSLSa3U$default(m646backgroundbw27NRU$default, false, null, null, null, ((AlertCta.FullCard) alertCta7).getOnClick(), 15, null);
                            }
                            Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(m646backgroundbw27NRU$default, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                            if (z6) {
                                modifier4 = m1222paddingVpY3zN4;
                                startRestartGroup.startReplaceGroup(168159369);
                            } else {
                                startRestartGroup.startReplaceGroup(1391054019);
                                ComposerKt.sourceInformation(startRestartGroup, "118@4912L12");
                                BorderKt.m659borderxT4_qwU$default(m1222paddingVpY3zN4, CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6).getWidth(), j2, null, 4, null);
                                modifier4 = m1222paddingVpY3zN4;
                            }
                            startRestartGroup.endReplaceGroup();
                            startRestartGroup.endReplaceGroup();
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, startRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, modifier4);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            AlertCta alertCta8 = alertCta7;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            startRestartGroup.startReusableNode();
                            if (!startRestartGroup.getInserting()) {
                                startRestartGroup.createNode(constructor);
                            } else {
                                startRestartGroup.useNode();
                            }
                            m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                            }
                            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1518559832, "C139@5680L1121:Alert.kt#o4hur0");
                            if (icon == null) {
                                startRestartGroup.startReplaceGroup(1518495382);
                                ComposerKt.sourceInformation(startRestartGroup, "*124@5136L124");
                                IconInterface iconInterface = icon;
                                rowScopeInstance = rowScopeInstance2;
                                alertStyle3 = info;
                                str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                                z5 = z4;
                                alertCta4 = alertCta8;
                                str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                                i7 = -1159599143;
                                i8 = 6;
                                UniconKt.m12227UniconfWhpE4E(iconInterface, null, null, j3, false, 0, startRestartGroup, 48, 52);
                                Unit unit = Unit.INSTANCE;
                                startRestartGroup.endReplaceGroup();
                                Unit unit2 = Unit.INSTANCE;
                            } else {
                                startRestartGroup.startReplaceGroup(1518495381);
                                startRestartGroup.endReplaceGroup();
                                rowScopeInstance = rowScopeInstance2;
                                alertStyle3 = info;
                                str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                                str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                                z5 = z4;
                                alertCta4 = alertCta8;
                                i7 = -1159599143;
                                i8 = 6;
                            }
                            if (num != null) {
                                startRestartGroup.startReplaceGroup(1518675987);
                                startRestartGroup.endReplaceGroup();
                                modifier5 = modifier6;
                            } else {
                                startRestartGroup.startReplaceGroup(1518675988);
                                ComposerKt.sourceInformation(startRestartGroup, "*131@5330L59,132@5418L44,136@5635L12,133@5475L186");
                                LottieCompositionResult rememberLottieComposition = RememberLottieCompositionKt.rememberLottieComposition(LottieCompositionSpec.RawRes.m10141boximpl(LottieCompositionSpec.RawRes.m10142constructorimpl(num.intValue())), null, null, null, null, null, startRestartGroup, 0, 62);
                                modifier5 = modifier6;
                                final LottieAnimationState animateLottieCompositionAsState = AnimateLottieCompositionAsStateKt.animateLottieCompositionAsState(Alert$lambda$11$lambda$7$lambda$3(rememberLottieComposition), false, false, false, null, 0.0f, 0, null, false, false, startRestartGroup, 0, 1022);
                                Modifier m1273size3ABfNKs = SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12335getUniconDefaultD9Ej5fM());
                                LottieComposition Alert$lambda$11$lambda$7$lambda$3 = Alert$lambda$11$lambda$7$lambda$3(rememberLottieComposition);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2059199105, "CC(remember):Alert.kt#9igjgp");
                                boolean changed = startRestartGroup.changed(animateLottieCompositionAsState);
                                Object rememberedValue = startRestartGroup.rememberedValue();
                                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.AlertKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            float Alert$lambda$11$lambda$7$lambda$4;
                                            Alert$lambda$11$lambda$7$lambda$4 = AlertKt.Alert$lambda$11$lambda$7$lambda$4(LottieAnimationState.this);
                                            return Float.valueOf(Alert$lambda$11$lambda$7$lambda$4);
                                        }
                                    };
                                    startRestartGroup.updateRememberedValue(rememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                LottieAnimationKt.LottieAnimation(Alert$lambda$11$lambda$7$lambda$3, (Function0) rememberedValue, m1273size3ABfNKs, false, false, false, false, null, false, null, null, null, false, false, null, null, false, startRestartGroup, 384, 0, 131064);
                                startRestartGroup = startRestartGroup;
                                Unit unit3 = Unit.INSTANCE;
                                startRestartGroup.endReplaceGroup();
                                Unit unit4 = Unit.INSTANCE;
                            }
                            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                            Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getStart(), startRestartGroup, i8);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, i7, str3);
                            hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, str4);
                            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            startRestartGroup.startReusableNode();
                            if (!startRestartGroup.getInserting()) {
                                startRestartGroup.createNode(constructor2);
                            } else {
                                startRestartGroup.useNode();
                            }
                            m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
                            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                            }
                            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1702116315, "C:Alert.kt#o4hur0");
                            if (str != null) {
                                startRestartGroup.startReplaceGroup(-1702131569);
                                startRestartGroup.endReplaceGroup();
                                alertCta5 = alertCta4;
                            } else {
                                startRestartGroup.startReplaceGroup(-1702131568);
                                ComposerKt.sourceInformation(startRestartGroup, "*146@5950L10,147@6012L6,144@5868L200");
                                Composer composer2 = startRestartGroup;
                                alertCta5 = alertCta4;
                                TextKt.m2626Text4IGK_g(str, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, i8).getInterface().getOnFeedback().m12596getLightest0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, i8).getLabel2(), composer2, 0, 0, 65530);
                                startRestartGroup = composer2;
                                Unit unit5 = Unit.INSTANCE;
                                startRestartGroup.endReplaceGroup();
                                Unit unit6 = Unit.INSTANCE;
                            }
                            if (str2 != null) {
                                startRestartGroup.startReplaceGroup(-1701866488);
                                startRestartGroup.endReplaceGroup();
                            } else {
                                startRestartGroup.startReplaceGroup(-1701866487);
                                ComposerKt.sourceInformation(startRestartGroup, "*151@6134L239");
                                MarkdownViewKt.m12080MarkdownViewG_u8Q3M(str2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, R.style.Body2, R.color.InterfaceOnFeedbackLightest, 0, 0, startRestartGroup, 48, 100);
                                Unit unit7 = Unit.INSTANCE;
                                startRestartGroup.endReplaceGroup();
                                Unit unit8 = Unit.INSTANCE;
                            }
                            alertCta6 = alertCta5;
                            if (alertCta6 instanceof AlertCta.LinkBottom) {
                                startRestartGroup.startReplaceGroup(-1707931420);
                            } else {
                                startRestartGroup.startReplaceGroup(-1701538755);
                                ComposerKt.sourceInformation(startRestartGroup, "159@6450L327");
                                AlertCta.LinkBottom linkBottom = (AlertCta.LinkBottom) alertCta6;
                                Composer composer3 = startRestartGroup;
                                LinkSimpleKt.m12065LinkSimple64BRcE(linkBottom.getLabel(), linkBottom.getTestTag() != null ? TestTagKt.testTag(Modifier.INSTANCE, linkBottom.getTestTag()) : Modifier.INSTANCE, TextAlign.INSTANCE.m8705getEnde0LSkKk(), null, null, LinkSimpleStyle.SmallOnFeedbackLightest.INSTANCE, null, false, linkBottom.getOnClick(), composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 216);
                                startRestartGroup = composer3;
                            }
                            startRestartGroup.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            startRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            if (!z5) {
                                startRestartGroup.startReplaceGroup(-2029170395);
                                ComposerKt.sourceInformation(startRestartGroup, "173@7117L6,169@6859L305");
                                AlertCta.FullCard fullCard = (AlertCta.FullCard) alertCta6;
                                UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("arrow-right-01"), null, AccessibilityUtilsKt.autoRtl(Modifier.INSTANCE).then(fullCard.getTestTag() != null ? TestTagKt.testTag(Modifier.INSTANCE, fullCard.getTestTag()) : Modifier.INSTANCE), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, startRestartGroup, 48, 48);
                                startRestartGroup.endReplaceGroup();
                            } else if (alertCta6 instanceof AlertCta.Link) {
                                startRestartGroup.startReplaceGroup(1520562431);
                                ComposerKt.sourceInformation(startRestartGroup, "175@7197L303");
                                AlertCta.Link link = (AlertCta.Link) alertCta6;
                                Composer composer4 = startRestartGroup;
                                LinkSimpleKt.m12065LinkSimple64BRcE(link.getLabel(), link.getTestTag() != null ? TestTagKt.testTag(Modifier.INSTANCE, link.getTestTag()) : Modifier.INSTANCE, TextAlign.INSTANCE.m8705getEnde0LSkKk(), null, null, LinkSimpleStyle.SmallOnFeedbackLightest.INSTANCE, null, false, link.getOnClick(), composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 216);
                                startRestartGroup = composer4;
                                startRestartGroup.endReplaceGroup();
                            } else {
                                startRestartGroup.startReplaceGroup(-2029149512);
                                startRestartGroup.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            startRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            alertCta3 = alertCta6;
                            z3 = z6;
                            alertStyle2 = alertStyle3;
                            modifier3 = modifier5;
                        } else if (Intrinsics.areEqual(info, AlertStyle.Positive.INSTANCE)) {
                            startRestartGroup.startReplaceGroup(-879887186);
                            ComposerKt.sourceInformation(startRestartGroup, "81@3384L6,82@3471L6,83@3553L6");
                            m12576getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getPositive().m12556getLightest0d7_KjU();
                            m12575getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getPositive().m12555getLight0d7_KjU();
                            m12578getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getPositive().m12558getStrong0d7_KjU();
                            icon = HugeIcons.INSTANCE.getIcon("checkmark-circle-02");
                            startRestartGroup.endReplaceGroup();
                        } else if (info instanceof AlertStyle.Tip) {
                            startRestartGroup.startReplaceGroup(-879512210);
                            ComposerKt.sourceInformation(startRestartGroup, "89@3763L6,90@3845L6,91@3922L6");
                            m12576getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU();
                            m12575getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getTip().m12565getLight0d7_KjU();
                            m12578getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU();
                            icon = ((AlertStyle.Tip) info).getIcon();
                            startRestartGroup.endReplaceGroup();
                        } else {
                            if (!Intrinsics.areEqual(info, AlertStyle.Warning.INSTANCE)) {
                                startRestartGroup.startReplaceGroup(1772697116);
                                startRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            startRestartGroup.startReplaceGroup(-879166405);
                            ComposerKt.sourceInformation(startRestartGroup, "97@4111L6,98@4197L6,99@4278L6");
                            m12576getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getWarning().m12576getLightest0d7_KjU();
                            m12575getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getWarning().m12575getLight0d7_KjU();
                            m12578getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getWarning().m12578getStrong0d7_KjU();
                            icon = HugeIcons.INSTANCE.getIcon("alert-02");
                            startRestartGroup.endReplaceGroup();
                        }
                        j = m12576getLightest0d7_KjU;
                        j2 = m12575getLight0d7_KjU;
                        j3 = m12578getStrong0d7_KjU;
                        num = null;
                        startRestartGroup.startReplaceGroup(1772779672);
                        ComposerKt.sourceInformation(startRestartGroup, "");
                        Modifier m646backgroundbw27NRU$default2 = BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(modifier6, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getMedium()), j, null, 2, null);
                        z4 = alertCta7 instanceof AlertCta.FullCard;
                        if (z4) {
                        }
                        Modifier m1222paddingVpY3zN42 = PaddingKt.m1222paddingVpY3zN4(m646backgroundbw27NRU$default2, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                        if (z6) {
                        }
                        startRestartGroup.endReplaceGroup();
                        startRestartGroup.endReplaceGroup();
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical m1080spacedBy0680j_43 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1080spacedBy0680j_43, centerVertically2, startRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, modifier4);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        AlertCta alertCta82 = alertCta7;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        }
                        startRestartGroup.startReusableNode();
                        if (!startRestartGroup.getInserting()) {
                        }
                        m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                        Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!m5397constructorimpl.getInserting()) {
                        }
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash3);
                        Updater.m5404setimpl(m5397constructorimpl, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance22 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1518559832, "C139@5680L1121:Alert.kt#o4hur0");
                        if (icon == null) {
                        }
                        if (num != null) {
                        }
                        Modifier weight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Arrangement.HorizontalOrVertical m1080spacedBy0680j_422 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_422, Alignment.INSTANCE.getStart(), startRestartGroup, i8);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, i7, str3);
                        hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap22 = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier22 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default2);
                        Function0<ComposeUiNode> constructor22 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, str4);
                        if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        }
                        startRestartGroup.startReusableNode();
                        if (!startRestartGroup.getInserting()) {
                        }
                        m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
                        Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap22, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash22 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!m5397constructorimpl2.getInserting()) {
                        }
                        m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                        m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash22);
                        Updater.m5404setimpl(m5397constructorimpl2, materializeModifier22, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1702116315, "C:Alert.kt#o4hur0");
                        if (str != null) {
                        }
                        if (str2 != null) {
                        }
                        alertCta6 = alertCta5;
                        if (alertCta6 instanceof AlertCta.LinkBottom) {
                        }
                        startRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        startRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        if (!z5) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        startRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        alertCta3 = alertCta6;
                        z3 = z6;
                        alertStyle2 = alertStyle3;
                        modifier3 = modifier5;
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AlertKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit Alert$lambda$12;
                                Alert$lambda$12 = AlertKt.Alert$lambda$12(str, str2, modifier3, alertStyle2, alertCta3, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                return Alert$lambda$12;
                            }
                        });
                        return;
                    }
                    return;
                }
                z2 = z;
                if (startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            alertCta2 = alertCta;
            i6 = i2 & 32;
            if (i6 != 0) {
            }
            z2 = z;
            if (startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        i5 = i2 & 16;
        if (i5 == 0) {
        }
        alertCta2 = alertCta;
        i6 = i2 & 32;
        if (i6 != 0) {
        }
        z2 = z;
        if (startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final LottieComposition Alert$lambda$11$lambda$7$lambda$3(LottieCompositionResult lottieCompositionResult) {
        return lottieCompositionResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float Alert$lambda$11$lambda$7$lambda$4(LottieAnimationState lottieAnimationState) {
        return lottieAnimationState.getValue().floatValue();
    }

    public static final void AlertErrorPreview(@PreviewParameter(provider = StyleProvider.class) final Pair<? extends AlertStyle, ? extends AlertCta> args, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(args, "args");
        Composer startRestartGroup = composer.startRestartGroup(-1056406528);
        ComposerKt.sourceInformation(startRestartGroup, "C(AlertErrorPreview)N(args)253@9995L509,253@9980L524:Alert.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(args) : startRestartGroup.changedInstance(args) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1056406528, i2, -1, "com.moneyfarm.ds.composables.AlertErrorPreview (Alert.kt:251)");
            }
            final AlertStyle component1 = args.component1();
            final AlertCta component2 = args.component2();
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-667060100, true, new Function2() { // from class: com.moneyfarm.ds.composables.AlertKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AlertErrorPreview$lambda$13;
                    AlertErrorPreview$lambda$13 = AlertKt.AlertErrorPreview$lambda$13(AlertStyle.this, component2, (Composer) obj, ((Integer) obj2).intValue());
                    return AlertErrorPreview$lambda$13;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AlertKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AlertErrorPreview$lambda$14;
                    AlertErrorPreview$lambda$14 = AlertKt.AlertErrorPreview$lambda$14(Pair.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return AlertErrorPreview$lambda$14;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AlertErrorPreview$lambda$13(AlertStyle alertStyle, AlertCta alertCta, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C254@10005L493:Alert.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-667060100, i, -1, "com.moneyfarm.ds.composables.AlertErrorPreview.<anonymous> (Alert.kt:254)");
            }
            Alert("My Alert's title", "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book.", SizeKt.fillMaxWidth$default(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(8)), 0.0f, 1, null), alertStyle, alertCta, false, composer, 390, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
