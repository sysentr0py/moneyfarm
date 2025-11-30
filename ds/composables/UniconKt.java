package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.ContentAlphaKt;
import androidx.compose.material.ContentColorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.mikepenz.iconics.compose.IconicsConfig;
import com.mikepenz.iconics.compose.IconicsPainter;
import com.mikepenz.iconics.typeface.IIcon;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: Unicon.kt */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u001aI\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a]\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\rH\u0003¢\u0006\u0002\u0010\u001b\u001a\r\u0010\u001c\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010 \u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010!\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010\"\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010#\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010$\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010%\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010&\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010'\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010(\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\"\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Unicon", "", "icon", "Lcom/mikepenz/iconics/typeface/IIcon;", "contentDescription", "", "modifier", "Landroidx/compose/ui/Modifier;", "tint", "Landroidx/compose/ui/graphics/Color;", "withBadge", "", "badgeCount", "", "Unicon-fWhpE4E", "(Lcom/mikepenz/iconics/typeface/IIcon;Ljava/lang/String;Landroidx/compose/ui/Modifier;JZILandroidx/compose/runtime/Composer;II)V", "ICON_TO_ROUND_BGSIZE_RATIO", "", "UniconWithRoundBG", "backgroundColor", "backgroundSize", "Landroidx/compose/ui/unit/Dp;", "iconColor", "UniconWithRoundBG-lqbfp2Q", "(Lcom/mikepenz/iconics/typeface/IIcon;Ljava/lang/String;Landroidx/compose/ui/Modifier;JFJZILandroidx/compose/runtime/Composer;II)V", "BadgeCount", MediaCallbackResultReceiver.KEY_COUNT, "(ILandroidx/compose/runtime/Composer;I)V", "UniconPreview", "(Landroidx/compose/runtime/Composer;I)V", "UniconWithBadgePreview", "UniconWithBadgeNegativePreview", "UniconWithBadgeZeroPreview", "UniconWithBadgePositivePreview", "UniconWithBadgeTooPositivePreview", "UniconWithRoundBGPreview", "UniconWithRoundBGWithBadgePreview", "UniconWithRoundBGWithBadgeNegativePreview", "UniconWithRoundBGWithBadgeZeroPreview", "UniconWithRoundBGWithBadgePositivePreview", "UniconWithRoundBGWithBadgeTooPositivePreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class UniconKt {
    private static final float ICON_TO_ROUND_BGSIZE_RATIO = 0.6f;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BadgeCount$lambda$9(int i, int i2, Composer composer, int i3) {
        BadgeCount(i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UniconPreview$lambda$10(int i, Composer composer, int i2) {
        UniconPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UniconWithBadgeNegativePreview$lambda$12(int i, Composer composer, int i2) {
        UniconWithBadgeNegativePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UniconWithBadgePositivePreview$lambda$14(int i, Composer composer, int i2) {
        UniconWithBadgePositivePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UniconWithBadgePreview$lambda$11(int i, Composer composer, int i2) {
        UniconWithBadgePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UniconWithBadgeTooPositivePreview$lambda$15(int i, Composer composer, int i2) {
        UniconWithBadgeTooPositivePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UniconWithBadgeZeroPreview$lambda$13(int i, Composer composer, int i2) {
        UniconWithBadgeZeroPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UniconWithRoundBGPreview$lambda$16(int i, Composer composer, int i2) {
        UniconWithRoundBGPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UniconWithRoundBGWithBadgeNegativePreview$lambda$18(int i, Composer composer, int i2) {
        UniconWithRoundBGWithBadgeNegativePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UniconWithRoundBGWithBadgePositivePreview$lambda$20(int i, Composer composer, int i2) {
        UniconWithRoundBGWithBadgePositivePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UniconWithRoundBGWithBadgePreview$lambda$17(int i, Composer composer, int i2) {
        UniconWithRoundBGWithBadgePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UniconWithRoundBGWithBadgeTooPositivePreview$lambda$21(int i, Composer composer, int i2) {
        UniconWithRoundBGWithBadgeTooPositivePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UniconWithRoundBGWithBadgeZeroPreview$lambda$19(int i, Composer composer, int i2) {
        UniconWithRoundBGWithBadgeZeroPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UniconWithRoundBG_lqbfp2Q$lambda$7(IIcon iIcon, String str, Modifier modifier, long j, float f, long j2, boolean z, int i, int i2, int i3, Composer composer, int i4) {
        m12228UniconWithRoundBGlqbfp2Q(iIcon, str, modifier, j, f, j2, z, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Unicon_fWhpE4E$lambda$3(IIcon iIcon, String str, Modifier modifier, long j, boolean z, int i, int i2, int i3, Composer composer, int i4) {
        m12227UniconfWhpE4E(iIcon, str, modifier, j, z, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0270, code lost:
    
        if (r3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L109;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x04b9  */
    /* renamed from: Unicon-fWhpE4E, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m12227UniconfWhpE4E(final IIcon icon, final String str, Modifier modifier, long j, boolean z, int i, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        long j2;
        int i5;
        boolean z2;
        int i6;
        int i7;
        Composer composer2;
        final Modifier modifier3;
        final long j3;
        final boolean z3;
        final int i8;
        ScopeUpdateScope endRestartGroup;
        Modifier.Companion companion;
        int i9;
        int i10;
        boolean z4;
        int hashCode;
        Composer m5397constructorimpl;
        boolean z5;
        boolean changed;
        long j4;
        int i11;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Composer startRestartGroup = composer.startRestartGroup(225748766);
        ComposerKt.sourceInformation(startRestartGroup, "C(Unicon)N(icon,contentDescription,modifier,tint:c#ui.graphics.Color,withBadge,badgeCount)38@1384L868:Unicon.kt#o4hur0");
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changedInstance(icon) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= startRestartGroup.changed(str) ? 32 : 16;
        }
        int i12 = i3 & 4;
        if (i12 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if ((i2 & 3072) != 0) {
                if ((i3 & 8) == 0) {
                    j2 = j;
                    if (startRestartGroup.changed(j2)) {
                        i11 = 2048;
                        i4 |= i11;
                    }
                } else {
                    j2 = j;
                }
                i11 = 1024;
                i4 |= i11;
            } else {
                j2 = j;
            }
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else if ((i2 & 24576) == 0) {
                z2 = z;
                i4 |= startRestartGroup.changed(z2) ? 16384 : 8192;
                i6 = i3 & 32;
                if (i6 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((196608 & i2) == 0) {
                    i7 = i;
                    i4 |= startRestartGroup.changed(i7) ? 131072 : 65536;
                    if (!startRestartGroup.shouldExecute((74899 & i4) == 74898, i4 & 1)) {
                        startRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(startRestartGroup, "35@1274L7,35@1313L7");
                        if ((i2 & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                            startRestartGroup.skipToGroupEnd();
                            if ((i3 & 8) != 0) {
                                i4 &= -7169;
                            }
                            i9 = i4;
                            companion = modifier2;
                        } else {
                            companion = i12 != 0 ? Modifier.INSTANCE : modifier2;
                            if ((i3 & 8) != 0) {
                                ProvidableCompositionLocal<Color> localContentColor = ContentColorKt.getLocalContentColor();
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object consume = startRestartGroup.consume(localContentColor);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                long m6114unboximpl = ((Color) consume).m6114unboximpl();
                                ProvidableCompositionLocal<Float> localContentAlpha = ContentAlphaKt.getLocalContentAlpha();
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object consume2 = startRestartGroup.consume(localContentAlpha);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                i4 &= -7169;
                                j2 = Color.m6103copywmQWz5c$default(m6114unboximpl, ((Number) consume2).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
                            }
                            if (i5 != 0) {
                                z2 = false;
                            }
                            if (i6 != 0) {
                                i10 = -1;
                                i9 = i4;
                                z4 = z2;
                                startRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(225748766, i9, -1, "com.moneyfarm.ds.composables.Unicon (Unicon.kt:38)");
                                }
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                Alignment center = Alignment.INSTANCE.getCenter();
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion2);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                                Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                                }
                                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 641368715, "C42@1462L238:Unicon.kt#o4hur0");
                                Modifier m1273size3ABfNKs = SizeKt.m1273size3ABfNKs(companion, Dimens.IconSize.INSTANCE.m12335getUniconDefaultD9Ej5fM());
                                IconicsConfig iconicsConfig = new IconicsConfig(false, null, new SolidColor(j2, null), null, null, null, 0, 0, 251, null);
                                int i13 = (i9 & WebSocketProtocol.PAYLOAD_SHORT) | (IconicsConfig.$stable << 9);
                                startRestartGroup.startReplaceableGroup(1851123357);
                                ComposerKt.sourceInformation(startRestartGroup, "C(Image)P(2,4,7,6!1,5)");
                                Alignment center2 = Alignment.INSTANCE.getCenter();
                                ContentScale fit = ContentScale.INSTANCE.getFit();
                                z5 = z4;
                                startRestartGroup.startReplaceableGroup(511388516);
                                ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                                changed = startRestartGroup.changed(icon) | startRestartGroup.changed(iconicsConfig);
                                Object rememberedValue = startRestartGroup.rememberedValue();
                                if (changed) {
                                    j4 = j2;
                                } else {
                                    j4 = j2;
                                }
                                rememberedValue = new IconicsPainter(icon, iconicsConfig);
                                startRestartGroup.updateRememberedValue(rememberedValue);
                                startRestartGroup.endReplaceableGroup();
                                int i14 = (i13 & b.p) | 8 | (i13 & 896);
                                int i15 = i13 >> 3;
                                int i16 = i9;
                                ImageKt.Image((IconicsPainter) rememberedValue, str, m1273size3ABfNKs, center2, fit, 1.0f, (ColorFilter) null, startRestartGroup, i14 | (i15 & 7168) | (57344 & i15) | (458752 & i15) | (i15 & 3670016), 0);
                                composer2 = startRestartGroup;
                                composer2.endReplaceableGroup();
                                if (!z5) {
                                    composer2.startReplaceGroup(641617613);
                                    ComposerKt.sourceInformation(composer2, "52@1731L513");
                                    Modifier m1273size3ABfNKs2 = SizeKt.m1273size3ABfNKs(companion, Dimens.IconSize.INSTANCE.m12335getUniconDefaultD9Ej5fM());
                                    Alignment topEnd = Alignment.INSTANCE.getTopEnd();
                                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(topEnd, false);
                                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, m1273size3ABfNKs2);
                                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!(composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor2);
                                    } else {
                                        composer2.useNode();
                                    }
                                    Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer2);
                                    Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                                        m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                                        m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                                    }
                                    Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(composer2, 1327419609, "C59@2055L6,56@1877L357:Unicon.kt#o4hur0");
                                    Modifier.Companion companion3 = Modifier.INSTANCE;
                                    Dimens.BadgeSize badgeSize = Dimens.BadgeSize.INSTANCE;
                                    Modifier m645backgroundbw27NRU = BackgroundKt.m645backgroundbw27NRU(SizeKt.m1273size3ABfNKs(companion3, i10 < 0 ? badgeSize.m12316getMD9Ej5fM() : badgeSize.m12315getLD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getAccent().getToken().getPrimary().m12391getRegular0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                                    Alignment center3 = Alignment.INSTANCE.getCenter();
                                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                                    Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, m645backgroundbw27NRU);
                                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!(composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor3);
                                    } else {
                                        composer2.useNode();
                                    }
                                    Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer2);
                                    Updater.m5404setimpl(m5397constructorimpl3, maybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                                        m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                                        m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                                    }
                                    Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(composer2, 1971240186, "C62@2190L30:Unicon.kt#o4hur0");
                                    BadgeCount(i10, composer2, (i16 >> 15) & 14);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                } else {
                                    composer2.startReplaceGroup(639892990);
                                }
                                composer2.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                modifier3 = companion;
                                i8 = i10;
                                z3 = z5;
                                j3 = j4;
                            } else {
                                i9 = i4;
                            }
                        }
                        z4 = z2;
                        i10 = i7;
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        Modifier.Companion companion22 = Modifier.INSTANCE;
                        Alignment center4 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy maybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(startRestartGroup, companion22);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        }
                        startRestartGroup.startReusableNode();
                        if (!startRestartGroup.getInserting()) {
                        }
                        m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                        Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!m5397constructorimpl.getInserting()) {
                        }
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash4);
                        Updater.m5404setimpl(m5397constructorimpl, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 641368715, "C42@1462L238:Unicon.kt#o4hur0");
                        Modifier m1273size3ABfNKs3 = SizeKt.m1273size3ABfNKs(companion, Dimens.IconSize.INSTANCE.m12335getUniconDefaultD9Ej5fM());
                        IconicsConfig iconicsConfig2 = new IconicsConfig(false, null, new SolidColor(j2, null), null, null, null, 0, 0, 251, null);
                        int i132 = (i9 & WebSocketProtocol.PAYLOAD_SHORT) | (IconicsConfig.$stable << 9);
                        startRestartGroup.startReplaceableGroup(1851123357);
                        ComposerKt.sourceInformation(startRestartGroup, "C(Image)P(2,4,7,6!1,5)");
                        Alignment center22 = Alignment.INSTANCE.getCenter();
                        ContentScale fit2 = ContentScale.INSTANCE.getFit();
                        z5 = z4;
                        startRestartGroup.startReplaceableGroup(511388516);
                        ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                        changed = startRestartGroup.changed(icon) | startRestartGroup.changed(iconicsConfig2);
                        Object rememberedValue2 = startRestartGroup.rememberedValue();
                        if (changed) {
                        }
                        rememberedValue2 = new IconicsPainter(icon, iconicsConfig2);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                        startRestartGroup.endReplaceableGroup();
                        int i142 = (i132 & b.p) | 8 | (i132 & 896);
                        int i152 = i132 >> 3;
                        int i162 = i9;
                        ImageKt.Image((IconicsPainter) rememberedValue2, str, m1273size3ABfNKs3, center22, fit2, 1.0f, (ColorFilter) null, startRestartGroup, i142 | (i152 & 7168) | (57344 & i152) | (458752 & i152) | (i152 & 3670016), 0);
                        composer2 = startRestartGroup;
                        composer2.endReplaceableGroup();
                        if (!z5) {
                        }
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        modifier3 = companion;
                        i8 = i10;
                        z3 = z5;
                        j3 = j4;
                    } else {
                        composer2 = startRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        j3 = j2;
                        z3 = z2;
                        i8 = i7;
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.UniconKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit Unicon_fWhpE4E$lambda$3;
                                Unicon_fWhpE4E$lambda$3 = UniconKt.Unicon_fWhpE4E$lambda$3(IIcon.this, str, modifier3, j3, z3, i8, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                return Unicon_fWhpE4E$lambda$3;
                            }
                        });
                        return;
                    }
                    return;
                }
                i7 = i;
                if (!startRestartGroup.shouldExecute((74899 & i4) == 74898, i4 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            z2 = z;
            i6 = i3 & 32;
            if (i6 != 0) {
            }
            i7 = i;
            if (!startRestartGroup.shouldExecute((74899 & i4) == 74898, i4 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        if ((i2 & 3072) != 0) {
        }
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        z2 = z;
        i6 = i3 & 32;
        if (i6 != 0) {
        }
        i7 = i;
        if (!startRestartGroup.shouldExecute((74899 & i4) == 74898, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0103  */
    /* renamed from: UniconWithRoundBG-lqbfp2Q, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m12228UniconWithRoundBGlqbfp2Q(final IIcon icon, final String str, Modifier modifier, long j, float f, long j2, boolean z, int i, Composer composer, final int i2, final int i3) {
        int i4;
        long j3;
        int i5;
        float f2;
        long j4;
        int i6;
        int i7;
        int i8;
        final Modifier modifier2;
        Composer composer2;
        final long j5;
        final float f3;
        final long j6;
        final boolean z2;
        final int i9;
        ScopeUpdateScope endRestartGroup;
        Modifier modifier3;
        float f4;
        boolean z3;
        long j7;
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Composer startRestartGroup = composer.startRestartGroup(545028138);
        ComposerKt.sourceInformation(startRestartGroup, "C(UniconWithRoundBG)N(icon,contentDescription,modifier,backgroundColor:c#ui.graphics.Color,backgroundSize:c#ui.unit.Dp,iconColor:c#ui.graphics.Color,withBadge,badgeCount)83@2759L815:Unicon.kt#o4hur0");
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changedInstance(icon) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= startRestartGroup.changed(str) ? 32 : 16;
        }
        int i12 = i3 & 4;
        if (i12 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= startRestartGroup.changed(modifier) ? 256 : 128;
            if ((i2 & 3072) != 0) {
                j3 = j;
                i4 |= ((i3 & 8) == 0 && startRestartGroup.changed(j3)) ? 2048 : 1024;
            } else {
                j3 = j;
            }
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else if ((i2 & 24576) == 0) {
                f2 = f;
                i4 |= startRestartGroup.changed(f2) ? 16384 : 8192;
                if ((196608 & i2) == 0) {
                    if ((i3 & 32) == 0) {
                        j4 = j2;
                        if (startRestartGroup.changed(j4)) {
                            i11 = 131072;
                            i4 |= i11;
                        }
                    } else {
                        j4 = j2;
                    }
                    i11 = 65536;
                    i4 |= i11;
                } else {
                    j4 = j2;
                }
                i6 = i3 & 64;
                if (i6 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    i4 |= startRestartGroup.changed(z) ? 1048576 : 524288;
                }
                i7 = i3 & 128;
                if (i7 != 0) {
                    i4 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    i8 = i7;
                    i4 |= startRestartGroup.changed(i) ? 8388608 : 4194304;
                    if (!startRestartGroup.shouldExecute((i4 & 4793491) == 4793490, i4 & 1)) {
                        startRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(startRestartGroup, "78@2521L6,80@2657L6");
                        if ((i2 & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                            startRestartGroup.skipToGroupEnd();
                            if ((i3 & 8) != 0) {
                                i4 &= -7169;
                            }
                            if ((i3 & 32) != 0) {
                                i4 &= -458753;
                            }
                            z3 = z;
                            i10 = i;
                            f4 = f2;
                            j7 = j4;
                            modifier3 = modifier;
                        } else {
                            Modifier.Companion companion = i12 != 0 ? Modifier.INSTANCE : modifier;
                            if ((i3 & 8) != 0) {
                                j3 = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getInfo().m12536getLightest0d7_KjU();
                                i4 &= -7169;
                            }
                            float m12333getUniconBgSizeD9Ej5fM = i5 != 0 ? Dimens.IconSize.INSTANCE.m12333getUniconBgSizeD9Ej5fM() : f2;
                            if ((i3 & 32) != 0) {
                                j4 = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getInfo().m12538getStrong0d7_KjU();
                                i4 &= -458753;
                            }
                            boolean z4 = i6 != 0 ? false : z;
                            if (i8 != 0) {
                                modifier3 = companion;
                                i10 = -1;
                                f4 = m12333getUniconBgSizeD9Ej5fM;
                                z3 = z4;
                                j7 = j4;
                            } else {
                                modifier3 = companion;
                                f4 = m12333getUniconBgSizeD9Ej5fM;
                                z3 = z4;
                                j7 = j4;
                                i10 = i;
                            }
                        }
                        long j8 = j3;
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(545028138, i4, -1, "com.moneyfarm.ds.composables.UniconWithRoundBG (Unicon.kt:83)");
                        }
                        Modifier m645backgroundbw27NRU = BackgroundKt.m645backgroundbw27NRU(SizeKt.m1273size3ABfNKs(modifier3, f4), j8, RoundedCornerShapeKt.getCircleShape());
                        Alignment center = Alignment.INSTANCE.getCenter();
                        int i13 = i4;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        Modifier modifier4 = modifier3;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m645backgroundbw27NRU);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(startRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        startRestartGroup.startReusableNode();
                        if (startRestartGroup.getInserting()) {
                            startRestartGroup.createNode(constructor);
                        } else {
                            startRestartGroup.useNode();
                        }
                        Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                        Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                            m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                            m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                        }
                        Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 57627876, "C89@2917L655:Unicon.kt#o4hur0");
                        Modifier fillMaxSize = SizeKt.fillMaxSize(Modifier.INSTANCE, 0.6f);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxSize);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int i14 = i10;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(startRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        startRestartGroup.startReusableNode();
                        if (startRestartGroup.getInserting()) {
                            startRestartGroup.createNode(constructor2);
                        } else {
                            startRestartGroup.useNode();
                        }
                        Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
                        Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                            m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                            m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                        }
                        Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -111021105, "C90@2992L124:Unicon.kt#o4hur0");
                        float f5 = f4;
                        m12227UniconfWhpE4E(icon, str, null, j7, false, 0, startRestartGroup, ((i13 >> 6) & 7168) | (i13 & WebSocketProtocol.PAYLOAD_SHORT), 52);
                        if (z3) {
                            startRestartGroup.startReplaceGroup(-110878878);
                            ComposerKt.sourceInformation(startRestartGroup, "100@3377L6,96@3154L402");
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            Dimens.BadgeSize badgeSize = Dimens.BadgeSize.INSTANCE;
                            Modifier m645backgroundbw27NRU2 = BackgroundKt.m645backgroundbw27NRU(boxScopeInstance2.align(SizeKt.m1273size3ABfNKs(companion2, i14 < 0 ? badgeSize.m12316getMD9Ej5fM() : badgeSize.m12315getLD9Ej5fM()), Alignment.INSTANCE.getTopEnd()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getAccent().getToken().getPrimary().m12391getRegular0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                            Alignment center2 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, m645backgroundbw27NRU2);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            startRestartGroup.startReusableNode();
                            if (startRestartGroup.getInserting()) {
                                startRestartGroup.createNode(constructor3);
                            } else {
                                startRestartGroup.useNode();
                            }
                            Composer m5397constructorimpl3 = Updater.m5397constructorimpl(startRestartGroup);
                            Updater.m5404setimpl(m5397constructorimpl3, maybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                            }
                            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 824039598, "C103@3512L30:Unicon.kt#o4hur0");
                            i9 = i14;
                            BadgeCount(i9, startRestartGroup, (i13 >> 21) & 14);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            startRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        } else {
                            i9 = i14;
                            startRestartGroup.startReplaceGroup(-114007956);
                        }
                        startRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        startRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        startRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f3 = f5;
                        composer2 = startRestartGroup;
                        z2 = z3;
                        j6 = j7;
                        modifier2 = modifier4;
                        j5 = j8;
                    } else {
                        startRestartGroup.skipToGroupEnd();
                        modifier2 = modifier;
                        composer2 = startRestartGroup;
                        j5 = j3;
                        f3 = f2;
                        j6 = j4;
                        z2 = z;
                        i9 = i;
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.UniconKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit UniconWithRoundBG_lqbfp2Q$lambda$7;
                                UniconWithRoundBG_lqbfp2Q$lambda$7 = UniconKt.UniconWithRoundBG_lqbfp2Q$lambda$7(IIcon.this, str, modifier2, j5, f3, j6, z2, i9, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                return UniconWithRoundBG_lqbfp2Q$lambda$7;
                            }
                        });
                        return;
                    }
                    return;
                }
                i8 = i7;
                if (!startRestartGroup.shouldExecute((i4 & 4793491) == 4793490, i4 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            f2 = f;
            if ((196608 & i2) == 0) {
            }
            i6 = i3 & 64;
            if (i6 != 0) {
            }
            i7 = i3 & 128;
            if (i7 != 0) {
            }
            i8 = i7;
            if (!startRestartGroup.shouldExecute((i4 & 4793491) == 4793490, i4 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        if ((i2 & 3072) != 0) {
        }
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        f2 = f;
        if ((196608 & i2) == 0) {
        }
        i6 = i3 & 64;
        if (i6 != 0) {
        }
        i7 = i3 & 128;
        if (i7 != 0) {
        }
        i8 = i7;
        if (!startRestartGroup.shouldExecute((i4 & 4793491) == 4793490, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final void BadgeCount(final int i, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        String str;
        Composer startRestartGroup = composer.startRestartGroup(788621043);
        ComposerKt.sourceInformation(startRestartGroup, "C(BadgeCount)N(count):Unicon.kt#o4hur0");
        if ((i2 & 6) == 0) {
            i3 = (startRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(788621043, i3, -1, "com.moneyfarm.ds.composables.BadgeCount (Unicon.kt:110)");
            }
            if (i >= 0) {
                startRestartGroup.startReplaceGroup(338458938);
                ComposerKt.sourceInformation(startRestartGroup, "114@3761L10,115@3837L6,112@3655L229");
                Integer valueOf = Integer.valueOf(i);
                if (valueOf.intValue() >= 10) {
                    valueOf = null;
                }
                if (valueOf == null || (str = valueOf.toString()) == null) {
                    str = "9+";
                }
                TextKt.m2626Text4IGK_g(str, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getAccent().getOnToken().getPrimary().m12375getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, TextStyle.m8295copyp1EtxEg$default(MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getLabel3(), 0L, TextUnitKt.getSp(8), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null), startRestartGroup, 0, 0, 65530);
                composer2 = startRestartGroup;
            } else {
                composer2 = startRestartGroup;
                composer2.startReplaceGroup(334834511);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.UniconKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BadgeCount$lambda$9;
                    BadgeCount$lambda$9 = UniconKt.BadgeCount$lambda$9(i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return BadgeCount$lambda$9;
                }
            });
        }
    }

    public static final void UniconPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(362389012);
        ComposerKt.sourceInformation(startRestartGroup, "C(UniconPreview)123@4019L102:Unicon.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(362389012, i, -1, "com.moneyfarm.ds.composables.UniconPreview (Unicon.kt:123)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UniconKt.INSTANCE.m11980getLambda$46105320$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.UniconKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UniconPreview$lambda$10;
                    UniconPreview$lambda$10 = UniconKt.UniconPreview$lambda$10(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UniconPreview$lambda$10;
                }
            });
        }
    }

    public static final void UniconWithBadgePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1948138921);
        ComposerKt.sourceInformation(startRestartGroup, "C(UniconWithBadgePreview)132@4257L120:Unicon.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1948138921, i, -1, "com.moneyfarm.ds.composables.UniconWithBadgePreview (Unicon.kt:132)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UniconKt.INSTANCE.m11976getLambda$1448376365$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.UniconKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UniconWithBadgePreview$lambda$11;
                    UniconWithBadgePreview$lambda$11 = UniconKt.UniconWithBadgePreview$lambda$11(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UniconWithBadgePreview$lambda$11;
                }
            });
        }
    }

    public static final void UniconWithBadgeNegativePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1206726434);
        ComposerKt.sourceInformation(startRestartGroup, "C(UniconWithBadgeNegativePreview)141@4521L139:Unicon.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1206726434, i, -1, "com.moneyfarm.ds.composables.UniconWithBadgeNegativePreview (Unicon.kt:141)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UniconKt.INSTANCE.getLambda$122140830$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.UniconKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UniconWithBadgeNegativePreview$lambda$12;
                    UniconWithBadgeNegativePreview$lambda$12 = UniconKt.UniconWithBadgeNegativePreview$lambda$12(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UniconWithBadgeNegativePreview$lambda$12;
                }
            });
        }
    }

    public static final void UniconWithBadgeZeroPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(366299919);
        ComposerKt.sourceInformation(startRestartGroup, "C(UniconWithBadgeZeroPreview)150@4800L136:Unicon.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(366299919, i, -1, "com.moneyfarm.ds.composables.UniconWithBadgeZeroPreview (Unicon.kt:150)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UniconKt.INSTANCE.getLambda$101184139$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.UniconKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UniconWithBadgeZeroPreview$lambda$13;
                    UniconWithBadgeZeroPreview$lambda$13 = UniconKt.UniconWithBadgeZeroPreview$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UniconWithBadgeZeroPreview$lambda$13;
                }
            });
        }
    }

    public static final void UniconWithBadgePositivePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-446023714);
        ComposerKt.sourceInformation(startRestartGroup, "C(UniconWithBadgePositivePreview)159@5080L136:Unicon.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-446023714, i, -1, "com.moneyfarm.ds.composables.UniconWithBadgePositivePreview (Unicon.kt:159)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UniconKt.INSTANCE.m11977getLambda$1530609318$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.UniconKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UniconWithBadgePositivePreview$lambda$14;
                    UniconWithBadgePositivePreview$lambda$14 = UniconKt.UniconWithBadgePositivePreview$lambda$14(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UniconWithBadgePositivePreview$lambda$14;
                }
            });
        }
    }

    public static final void UniconWithBadgeTooPositivePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-760500412);
        ComposerKt.sourceInformation(startRestartGroup, "C(UniconWithBadgeTooPositivePreview)168@5363L137:Unicon.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-760500412, i, -1, "com.moneyfarm.ds.composables.UniconWithBadgeTooPositivePreview (Unicon.kt:168)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UniconKt.INSTANCE.m11982getLambda$611261368$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.UniconKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UniconWithBadgeTooPositivePreview$lambda$15;
                    UniconWithBadgeTooPositivePreview$lambda$15 = UniconKt.UniconWithBadgeTooPositivePreview$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UniconWithBadgeTooPositivePreview$lambda$15;
                }
            });
        }
    }

    public static final void UniconWithRoundBGPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(653939751);
        ComposerKt.sourceInformation(startRestartGroup, "C(UniconWithRoundBGPreview)177@5638L113:Unicon.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(653939751, i, -1, "com.moneyfarm.ds.composables.UniconWithRoundBGPreview (Unicon.kt:177)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UniconKt.INSTANCE.m11973getLambda$110581085$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.UniconKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UniconWithRoundBGPreview$lambda$16;
                    UniconWithRoundBGPreview$lambda$16 = UniconKt.UniconWithRoundBGPreview$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UniconWithRoundBGPreview$lambda$16;
                }
            });
        }
    }

    public static final void UniconWithRoundBGWithBadgePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1583428004);
        ComposerKt.sourceInformation(startRestartGroup, "C(UniconWithRoundBGWithBadgePreview)186@5898L131:Unicon.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1583428004, i, -1, "com.moneyfarm.ds.composables.UniconWithRoundBGWithBadgePreview (Unicon.kt:186)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UniconKt.INSTANCE.getLambda$1732667048$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.UniconKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UniconWithRoundBGWithBadgePreview$lambda$17;
                    UniconWithRoundBGWithBadgePreview$lambda$17 = UniconKt.UniconWithRoundBGWithBadgePreview$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UniconWithRoundBGWithBadgePreview$lambda$17;
                }
            });
        }
    }

    public static final void UniconWithRoundBGWithBadgeNegativePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1881342319);
        ComposerKt.sourceInformation(startRestartGroup, "C(UniconWithRoundBGWithBadgeNegativePreview)195@6184L150:Unicon.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1881342319, i, -1, "com.moneyfarm.ds.composables.UniconWithRoundBGWithBadgeNegativePreview (Unicon.kt:195)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UniconKt.INSTANCE.getLambda$1075114611$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.UniconKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UniconWithRoundBGWithBadgeNegativePreview$lambda$18;
                    UniconWithRoundBGWithBadgeNegativePreview$lambda$18 = UniconKt.UniconWithRoundBGWithBadgeNegativePreview$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UniconWithRoundBGWithBadgeNegativePreview$lambda$18;
                }
            });
        }
    }

    public static final void UniconWithRoundBGWithBadgeZeroPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1321055268);
        ComposerKt.sourceInformation(startRestartGroup, "C(UniconWithRoundBGWithBadgeZeroPreview)204@6485L147:Unicon.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1321055268, i, -1, "com.moneyfarm.ds.composables.UniconWithRoundBGWithBadgeZeroPreview (Unicon.kt:204)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UniconKt.INSTANCE.m11975getLambda$1430429984$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.UniconKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UniconWithRoundBGWithBadgeZeroPreview$lambda$19;
                    UniconWithRoundBGWithBadgeZeroPreview$lambda$19 = UniconKt.UniconWithRoundBGWithBadgeZeroPreview$lambda$19(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UniconWithRoundBGWithBadgeZeroPreview$lambda$19;
                }
            });
        }
    }

    public static final void UniconWithRoundBGWithBadgePositivePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(228592171);
        ComposerKt.sourceInformation(startRestartGroup, "C(UniconWithRoundBGWithBadgePositivePreview)213@6787L147:Unicon.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(228592171, i, -1, "com.moneyfarm.ds.composables.UniconWithRoundBGWithBadgePositivePreview (Unicon.kt:213)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UniconKt.INSTANCE.m11981getLambda$577635537$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.UniconKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UniconWithRoundBGWithBadgePositivePreview$lambda$20;
                    UniconWithRoundBGWithBadgePositivePreview$lambda$20 = UniconKt.UniconWithRoundBGWithBadgePositivePreview$lambda$20(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UniconWithRoundBGWithBadgePositivePreview$lambda$20;
                }
            });
        }
    }

    public static final void UniconWithRoundBGWithBadgeTooPositivePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(569351639);
        ComposerKt.sourceInformation(startRestartGroup, "C(UniconWithRoundBGWithBadgeTooPositivePreview)222@7092L148:Unicon.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(569351639, i, -1, "com.moneyfarm.ds.composables.UniconWithRoundBGWithBadgeTooPositivePreview (Unicon.kt:222)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UniconKt.INSTANCE.m11979getLambda$303178157$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.UniconKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UniconWithRoundBGWithBadgeTooPositivePreview$lambda$21;
                    UniconWithRoundBGWithBadgeTooPositivePreview$lambda$21 = UniconKt.UniconWithRoundBGWithBadgeTooPositivePreview$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UniconWithRoundBGWithBadgeTooPositivePreview$lambda$21;
                }
            });
        }
    }
}
