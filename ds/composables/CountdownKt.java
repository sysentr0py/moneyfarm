package com.moneyfarm.ds.composables;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: Countdown.kt */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001aM\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a1\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u0017\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0018\u001a\r\u0010\u0019\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0018\u001a\r\u0010\u001a\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0018\u001a\r\u0010\u001b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0018\u001a\r\u0010\u001c\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0018¨\u0006\u001d"}, d2 = {"CountdownGroup", "", "elements", "", "Lcom/moneyfarm/ds/composables/CountdownElementData;", "modifier", "Landroidx/compose/ui/Modifier;", "autoWrapColumnCount", "", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "itemVerticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "(Ljava/util/List;Landroidx/compose/ui/Modifier;ILandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;II)V", "CountdownElement", "header", "", MediaCallbackResultReceiver.KEY_COUNT, "range", "Lkotlin/ranges/IntRange;", "(Ljava/lang/String;ILandroidx/compose/ui/Modifier;Lkotlin/ranges/IntRange;Landroidx/compose/runtime/Composer;II)V", "CountdownGroupPreview", "(Landroidx/compose/runtime/Composer;I)V", "CountdownGroupWrappingPreview", "CountdownGroupAnimatedPreview", "CountdownElementAnimatedPreview", "CountdownElementPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CountdownKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountdownElement$lambda$7(String str, int i, Modifier modifier, IntRange intRange, int i2, int i3, Composer composer, int i4) {
        CountdownElement(str, i, modifier, intRange, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountdownElementAnimatedPreview$lambda$11(int i, Composer composer, int i2) {
        CountdownElementAnimatedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountdownElementPreview$lambda$12(int i, Composer composer, int i2) {
        CountdownElementPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountdownGroup$lambda$3(List list, Modifier modifier, int i, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, Alignment.Vertical vertical2, int i2, int i3, Composer composer, int i4) {
        CountdownGroup(list, modifier, i, horizontal, vertical, vertical2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountdownGroupAnimatedPreview$lambda$10(int i, Composer composer, int i2) {
        CountdownGroupAnimatedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountdownGroupPreview$lambda$8(int i, Composer composer, int i2) {
        CountdownGroupPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountdownGroupWrappingPreview$lambda$9(int i, Composer composer, int i2) {
        CountdownGroupWrappingPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CountdownGroup(final List<CountdownElementData> elements, Modifier modifier, int i, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, Alignment.Vertical vertical2, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        int i5;
        int i6;
        Arrangement.Horizontal horizontal2;
        int i7;
        Arrangement.HorizontalOrVertical horizontalOrVertical;
        int i8;
        Alignment.Vertical vertical3;
        final Modifier modifier3;
        final Arrangement.Horizontal horizontal3;
        final Arrangement.Vertical vertical4;
        final int i9;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(elements, "elements");
        Composer startRestartGroup = composer.startRestartGroup(1351594091);
        ComposerKt.sourceInformation(startRestartGroup, "C(CountdownGroup)N(elements,modifier,autoWrapColumnCount,horizontalArrangement,verticalArrangement,itemVerticalAlignment)64@2617L3073,53@2306L3384:Countdown.kt#o4hur0");
        int i10 = (i2 & 6) == 0 ? (startRestartGroup.changedInstance(elements) ? 4 : 2) | i2 : i2;
        int i11 = i3 & 2;
        if (i11 != 0) {
            i10 |= 48;
        } else if ((i2 & 48) == 0) {
            modifier2 = modifier;
            i10 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            i4 = i3 & 4;
            if (i4 == 0) {
                i10 |= 384;
            } else if ((i2 & 384) == 0) {
                i5 = i;
                i10 |= startRestartGroup.changed(i5) ? 256 : 128;
                i6 = i3 & 8;
                if (i6 != 0) {
                    i10 |= 3072;
                } else if ((i2 & 3072) == 0) {
                    horizontal2 = horizontal;
                    i10 |= startRestartGroup.changed(horizontal2) ? 2048 : 1024;
                    i7 = i3 & 16;
                    if (i7 == 0) {
                        i10 |= 24576;
                    } else if ((i2 & 24576) == 0) {
                        horizontalOrVertical = vertical;
                        i10 |= startRestartGroup.changed(horizontalOrVertical) ? 16384 : 8192;
                        i8 = i3 & 32;
                        if (i8 != 0) {
                            i10 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                            vertical3 = vertical2;
                        } else {
                            vertical3 = vertical2;
                            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                i10 |= startRestartGroup.changed(vertical3) ? 131072 : 65536;
                            }
                        }
                        if (!startRestartGroup.shouldExecute((i10 & 74899) != 74898, i10 & 1)) {
                            startRestartGroup.skipToGroupEnd();
                            modifier3 = modifier2;
                            horizontal3 = horizontal2;
                            vertical4 = horizontalOrVertical;
                            i9 = i5;
                        } else {
                            Modifier.Companion companion = i11 != 0 ? Modifier.INSTANCE : modifier2;
                            int i12 = i4 != 0 ? 2 : i5;
                            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = i6 != 0 ? Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()) : horizontal2;
                            if (i7 != 0) {
                                horizontalOrVertical = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                            }
                            if (i8 != 0) {
                                vertical3 = Alignment.INSTANCE.getTop();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1351594091, i10, -1, "com.moneyfarm.ds.composables.CountdownGroup (Countdown.kt:52)");
                            }
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1801823660, "CC(remember):Countdown.kt#9igjgp");
                            boolean z = ((i10 & 896) == 256) | ((i10 & 7168) == 2048) | ((57344 & i10) == 16384) | ((i10 & 458752) == 131072);
                            CountdownKt$CountdownGroup$1$1 rememberedValue = startRestartGroup.rememberedValue();
                            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = new CountdownKt$CountdownGroup$1$1(i12, horizontalOrVertical, m1080spacedBy0680j_4, vertical3);
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            }
                            MeasurePolicy measurePolicy = (MeasurePolicy) rememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
                            Updater.m5404setimpl(m5397constructorimpl, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                            }
                            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1579858656, "C:Countdown.kt#o4hur0");
                            startRestartGroup.startReplaceGroup(743700122);
                            ComposerKt.sourceInformation(startRestartGroup, "*57@2421L165");
                            for (CountdownElementData countdownElementData : elements) {
                                CountdownElement(countdownElementData.getHeader(), countdownElementData.getCount(), null, countdownElementData.getRange(), startRestartGroup, 0, 4);
                            }
                            startRestartGroup.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            startRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            int i13 = i12;
                            vertical4 = horizontalOrVertical;
                            i9 = i13;
                            modifier3 = companion;
                            horizontal3 = m1080spacedBy0680j_4;
                        }
                        final Alignment.Vertical vertical5 = vertical3;
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.CountdownKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit CountdownGroup$lambda$3;
                                    CountdownGroup$lambda$3 = CountdownKt.CountdownGroup$lambda$3(elements, modifier3, i9, horizontal3, vertical4, vertical5, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    return CountdownGroup$lambda$3;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    horizontalOrVertical = vertical;
                    i8 = i3 & 32;
                    if (i8 != 0) {
                    }
                    if (!startRestartGroup.shouldExecute((i10 & 74899) != 74898, i10 & 1)) {
                    }
                    final Alignment.Vertical vertical52 = vertical3;
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                horizontal2 = horizontal;
                i7 = i3 & 16;
                if (i7 == 0) {
                }
                horizontalOrVertical = vertical;
                i8 = i3 & 32;
                if (i8 != 0) {
                }
                if (!startRestartGroup.shouldExecute((i10 & 74899) != 74898, i10 & 1)) {
                }
                final Alignment.Vertical vertical522 = vertical3;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            i5 = i;
            i6 = i3 & 8;
            if (i6 != 0) {
            }
            horizontal2 = horizontal;
            i7 = i3 & 16;
            if (i7 == 0) {
            }
            horizontalOrVertical = vertical;
            i8 = i3 & 32;
            if (i8 != 0) {
            }
            if (!startRestartGroup.shouldExecute((i10 & 74899) != 74898, i10 & 1)) {
            }
            final Alignment.Vertical vertical5222 = vertical3;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i3 & 4;
        if (i4 == 0) {
        }
        i5 = i;
        i6 = i3 & 8;
        if (i6 != 0) {
        }
        horizontal2 = horizontal;
        i7 = i3 & 16;
        if (i7 == 0) {
        }
        horizontalOrVertical = vertical;
        i8 = i3 & 32;
        if (i8 != 0) {
        }
        if (!startRestartGroup.shouldExecute((i10 & 74899) != 74898, i10 & 1)) {
        }
        final Alignment.Vertical vertical52222 = vertical3;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CountdownElement(final String header, final int i, Modifier modifier, IntRange intRange, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        IntRange intRange2;
        final Modifier modifier3;
        final IntRange intRange3;
        ScopeUpdateScope endRestartGroup;
        Modifier.Companion companion;
        int i5;
        final IntRange range;
        int i6;
        Intrinsics.checkNotNullParameter(header, "header");
        Composer startRestartGroup = composer.startRestartGroup(521486417);
        ComposerKt.sourceInformation(startRestartGroup, "C(CountdownElement)N(header,count,modifier,range)157@6060L5,159@6150L15,160@6202L6,161@6215L1168,155@5959L1424:Countdown.kt#o4hur0");
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changed(header) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= startRestartGroup.changed(i) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if ((i2 & 3072) != 0) {
                if ((i3 & 8) == 0) {
                    intRange2 = intRange;
                    if (startRestartGroup.changedInstance(intRange2)) {
                        i6 = 2048;
                        i4 |= i6;
                    }
                } else {
                    intRange2 = intRange;
                }
                i6 = 1024;
                i4 |= i6;
            } else {
                intRange2 = intRange;
            }
            if (!startRestartGroup.shouldExecute((i4 & 1171) == 1170, i4 & 1)) {
                startRestartGroup.startDefaults();
                if ((i2 & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                    startRestartGroup.skipToGroupEnd();
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                    }
                    companion = modifier2;
                } else {
                    companion = i7 != 0 ? Modifier.INSTANCE : modifier2;
                    if ((i3 & 8) != 0) {
                        i5 = i4 & (-7169);
                        range = CountdownDefaults.INSTANCE.getRange();
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(521486417, i5, -1, "com.moneyfarm.ds.composables.CountdownElement (Countdown.kt:154)");
                        }
                        SurfaceKt.m2553SurfaceFjzlyU(SizeKt.m1274size6HolHcs(companion, CountdownDefaults.INSTANCE.m12010getSizeMYxV2XQ()), CountdownDefaults.INSTANCE.getShape(startRestartGroup, 6), CountdownDefaults.INSTANCE.getBackgroundColor(startRestartGroup, 6), 0L, CountdownDefaults.INSTANCE.getBorder(startRestartGroup, 6), CountdownDefaults.INSTANCE.m12008getElevationD9Ej5fM(), ComposableLambdaKt.rememberComposableLambda(1307941005, true, new Function2() { // from class: com.moneyfarm.ds.composables.CountdownKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit CountdownElement$lambda$6;
                                CountdownElement$lambda$6 = CountdownKt.CountdownElement$lambda$6(i, range, header, (Composer) obj, ((Integer) obj2).intValue());
                                return CountdownElement$lambda$6;
                            }
                        }, startRestartGroup, 54), startRestartGroup, 1769472, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        Modifier modifier4 = companion;
                        intRange3 = range;
                        modifier3 = modifier4;
                    }
                }
                i5 = i4;
                range = intRange2;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                SurfaceKt.m2553SurfaceFjzlyU(SizeKt.m1274size6HolHcs(companion, CountdownDefaults.INSTANCE.m12010getSizeMYxV2XQ()), CountdownDefaults.INSTANCE.getShape(startRestartGroup, 6), CountdownDefaults.INSTANCE.getBackgroundColor(startRestartGroup, 6), 0L, CountdownDefaults.INSTANCE.getBorder(startRestartGroup, 6), CountdownDefaults.INSTANCE.m12008getElevationD9Ej5fM(), ComposableLambdaKt.rememberComposableLambda(1307941005, true, new Function2() { // from class: com.moneyfarm.ds.composables.CountdownKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CountdownElement$lambda$6;
                        CountdownElement$lambda$6 = CountdownKt.CountdownElement$lambda$6(i, range, header, (Composer) obj, ((Integer) obj2).intValue());
                        return CountdownElement$lambda$6;
                    }
                }, startRestartGroup, 54), startRestartGroup, 1769472, 8);
                if (ComposerKt.isTraceInProgress()) {
                }
                Modifier modifier42 = companion;
                intRange3 = range;
                modifier3 = modifier42;
            } else {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                intRange3 = intRange2;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.CountdownKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CountdownElement$lambda$7;
                        CountdownElement$lambda$7 = CountdownKt.CountdownElement$lambda$7(header, i, modifier3, intRange3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return CountdownElement$lambda$7;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i2 & 3072) != 0) {
        }
        if (!startRestartGroup.shouldExecute((i4 & 1171) == 1170, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CountdownElement$lambda$6(int i, IntRange intRange, String str, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C162@6225L1152:Countdown.kt#o4hur0");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1307941005, i2, -1, "com.moneyfarm.ds.composables.CountdownElement.<anonymous> (Countdown.kt:162)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer, -103922997, "C167@6427L11,163@6246L516,180@6882L13,178@6775L592:Countdown.kt#o4hur0");
            Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(SizeKt.m1261heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CountdownDefaults.INSTANCE.m12009getHeaderMinHeightD9Ej5fM(), 0.0f, 2, null), CountdownDefaults.INSTANCE.getHeaderColor(composer, 6), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m646backgroundbw27NRU$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1160981250, "C172@6586L15,173@6649L15,169@6472L276:Countdown.kt#o4hur0");
            TextKt.m2626Text4IGK_g(str, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), CountdownDefaults.INSTANCE.getHeaderTextColor(composer, 6), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, CountdownDefaults.INSTANCE.getHeaderTextStyle(composer, 6), composer, 0, 3072, 57336);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            int coerceIn = RangesKt.coerceIn(i, (ClosedRange<Integer>) intRange);
            AnimatedContentKt.AnimatedContent(Integer.valueOf(coerceIn), ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), CountdownDefaults.INSTANCE.getAnimationSpec(composer, 6), null, null, null, ComposableSingletons$CountdownKt.INSTANCE.getLambda$22993229$designSystem_playStoreRelease(), composer, 1572864, 56);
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

    public static final void CountdownGroupPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(452405843);
        ComposerKt.sourceInformation(startRestartGroup, "C(CountdownGroupPreview)245@9708L356:Countdown.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(452405843, i, -1, "com.moneyfarm.ds.composables.CountdownGroupPreview (Countdown.kt:244)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CountdownKt.INSTANCE.m11542getLambda$312114993$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.CountdownKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CountdownGroupPreview$lambda$8;
                    CountdownGroupPreview$lambda$8 = CountdownKt.CountdownGroupPreview$lambda$8(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CountdownGroupPreview$lambda$8;
                }
            });
        }
    }

    public static final void CountdownGroupWrappingPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(204279599);
        ComposerKt.sourceInformation(startRestartGroup, "C(CountdownGroupWrappingPreview)260@10140L513:Countdown.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(204279599, i, -1, "com.moneyfarm.ds.composables.CountdownGroupWrappingPreview (Countdown.kt:259)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CountdownKt.INSTANCE.getLambda$1594567083$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.CountdownKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CountdownGroupWrappingPreview$lambda$9;
                    CountdownGroupWrappingPreview$lambda$9 = CountdownKt.CountdownGroupWrappingPreview$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CountdownGroupWrappingPreview$lambda$9;
                }
            });
        }
    }

    public static final void CountdownGroupAnimatedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-501914602);
        ComposerKt.sourceInformation(startRestartGroup, "C(CountdownGroupAnimatedPreview)279@10720L1225:Countdown.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-501914602, i, -1, "com.moneyfarm.ds.composables.CountdownGroupAnimatedPreview (Countdown.kt:278)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CountdownKt.INSTANCE.getLambda$888372882$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.CountdownKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CountdownGroupAnimatedPreview$lambda$10;
                    CountdownGroupAnimatedPreview$lambda$10 = CountdownKt.CountdownGroupAnimatedPreview$lambda$10(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CountdownGroupAnimatedPreview$lambda$10;
                }
            });
        }
    }

    public static final void CountdownElementAnimatedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-803279789);
        ComposerKt.sourceInformation(startRestartGroup, "C(CountdownElementAnimatedPreview)322@12023L534:Countdown.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-803279789, i, -1, "com.moneyfarm.ds.composables.CountdownElementAnimatedPreview (Countdown.kt:321)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CountdownKt.INSTANCE.m11543getLambda$471836721$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.CountdownKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CountdownElementAnimatedPreview$lambda$11;
                    CountdownElementAnimatedPreview$lambda$11 = CountdownKt.CountdownElementAnimatedPreview$lambda$11(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CountdownElementAnimatedPreview$lambda$11;
                }
            });
        }
    }

    public static final void CountdownElementPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1214824560);
        ComposerKt.sourceInformation(startRestartGroup, "C(CountdownElementPreview)348@12627L217:Countdown.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1214824560, i, -1, "com.moneyfarm.ds.composables.CountdownElementPreview (Countdown.kt:347)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CountdownKt.INSTANCE.m11540getLambda$1479940340$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.CountdownKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CountdownElementPreview$lambda$12;
                    CountdownElementPreview$lambda$12 = CountdownKt.CountdownElementPreview$lambda$12(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CountdownElementPreview$lambda$12;
                }
            });
        }
    }
}
