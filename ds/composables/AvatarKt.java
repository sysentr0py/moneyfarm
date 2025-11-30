package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.ds.utils.CoilAsyncImagePreviewKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Avatar.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\u001a'\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a!\u0010\b\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\n\u001a*\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\r2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0012\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0013\u001a\u001d\u0010\u0015\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0007¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u0017\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u0019\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u001a\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u001b\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u001c\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0013¨\u0006\u001d²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u008e\u0002"}, d2 = {"AvatarGroup", "", "imageUrls", "", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Avatar", "imageUrl", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Preview", "remoteResourceAvailable", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "AvatarPreview", "(Landroidx/compose/runtime/Composer;I)V", "AvatarPlaceholderPreview", "AvatarGroupPreview", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "AvatarGroupSinglePreview", "AvatarGroupSinglePlaceholderPreview", "AvatarGroupDoublePreview", "AvatarGroupDoublePlaceholderPreview", "AvatarGroupTriplePreview", "AvatarGroupTriplePlaceholderPreview", "designSystem_playStoreRelease", "spacing", "Landroidx/compose/ui/unit/Dp;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AvatarKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Avatar$lambda$9(String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Avatar(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AvatarGroup$lambda$8(List list, Modifier modifier, int i, int i2, Composer composer, int i3) {
        AvatarGroup(list, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AvatarGroupDoublePlaceholderPreview$lambda$22(int i, Composer composer, int i2) {
        AvatarGroupDoublePlaceholderPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AvatarGroupDoublePreview$lambda$21(int i, Composer composer, int i2) {
        AvatarGroupDoublePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AvatarGroupPreview$lambda$18(List list, int i, Composer composer, int i2) {
        AvatarGroupPreview(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AvatarGroupSinglePlaceholderPreview$lambda$20(int i, Composer composer, int i2) {
        AvatarGroupSinglePlaceholderPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AvatarGroupSinglePreview$lambda$19(int i, Composer composer, int i2) {
        AvatarGroupSinglePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AvatarGroupTriplePlaceholderPreview$lambda$24(int i, Composer composer, int i2) {
        AvatarGroupTriplePlaceholderPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AvatarGroupTriplePreview$lambda$23(int i, Composer composer, int i2) {
        AvatarGroupTriplePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AvatarPlaceholderPreview$lambda$15(int i, Composer composer, int i2) {
        AvatarPlaceholderPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AvatarPreview$lambda$14(int i, Composer composer, int i2) {
        AvatarPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$13(boolean z, Function2 function2, int i, int i2, Composer composer, int i3) {
        Preview(z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void AvatarGroup(final List<String> imageUrls, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
        Composer startRestartGroup = composer.startRestartGroup(1300395288);
        ComposerKt.sourceInformation(startRestartGroup, "C(AvatarGroup)N(imageUrls,modifier)30@1299L7,31@1326L33,35@1432L122,33@1365L324:Avatar.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(imageUrls) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1300395288, i3, -1, "com.moneyfarm.ds.composables.AvatarGroup (Avatar.kt:29)");
            }
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Density density = (Density) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -155606535, "CC(remember):Avatar.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m8846boximpl(Dp.m8848constructorimpl(0)), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -155603054, "CC(remember):Avatar.kt#9igjgp");
            boolean changed = startRestartGroup.changed(density);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.ds.composables.AvatarKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AvatarGroup$lambda$5$lambda$4;
                        AvatarGroup$lambda$5$lambda$4 = AvatarKt.AvatarGroup$lambda$5$lambda$4(Density.this, mutableState, (LayoutCoordinates) obj);
                        return AvatarGroup$lambda$5$lambda$4;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier onGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier, (Function1) rememberedValue2);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dp.m8848constructorimpl(-AvatarGroup$lambda$1(mutableState)));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getTop(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, onGloballyPositioned);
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
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1932633377, "C:Avatar.kt#o4hur0");
            startRestartGroup.startReplaceGroup(214751962);
            ComposerKt.sourceInformation(startRestartGroup, "*41@1663L10");
            List<String> list = imageUrls;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Avatar((String) it.next(), null, startRestartGroup, 0, 2);
                arrayList.add(Unit.INSTANCE);
            }
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AvatarKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AvatarGroup$lambda$8;
                    AvatarGroup$lambda$8 = AvatarKt.AvatarGroup$lambda$8(imageUrls, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return AvatarGroup$lambda$8;
                }
            });
        }
    }

    private static final float AvatarGroup$lambda$1(MutableState<Dp> mutableState) {
        return mutableState.getValue().m8862unboximpl();
    }

    private static final void AvatarGroup$lambda$2(MutableState<Dp> mutableState, float f) {
        mutableState.setValue(Dp.m8846boximpl(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AvatarGroup$lambda$5$lambda$4(Density density, MutableState mutableState, LayoutCoordinates coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        AvatarGroup$lambda$2(mutableState, Dp.m8848constructorimpl(density.mo805toDpu2uoSUM((int) (coordinates.mo7530getSizeYbymL2g() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)) / Dp.m8848constructorimpl(6)));
        return Unit.INSTANCE;
    }

    public static final void Avatar(String str, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final String str2;
        Composer startRestartGroup = composer.startRestartGroup(-168566180);
        ComposerKt.sourceInformation(startRestartGroup, "C(Avatar)N(imageUrl,modifier)48@1772L162:Avatar.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            str2 = str;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-168566180, i3, -1, "com.moneyfarm.ds.composables.Avatar (Avatar.kt:47)");
            }
            str2 = str;
            RemoteImageKt.RemoteImage(str2, RoundedCornerShapeKt.getCircleShape(), modifier2, Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("user-square"))), startRestartGroup, (i3 & 14) | ((i3 << 3) & 896), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AvatarKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Avatar$lambda$9;
                    Avatar$lambda$9 = AvatarKt.Avatar$lambda$9(str2, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return Avatar$lambda$9;
                }
            });
        }
    }

    private static final void Preview(final boolean z, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(1375197588);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(remoteResourceAvailable,content)58@2065L398,58@2050L413:Avatar.kt#o4hur0");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                z = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1375197588, i3, -1, "com.moneyfarm.ds.composables.Preview (Avatar.kt:57)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1706640656, true, new Function2() { // from class: com.moneyfarm.ds.composables.AvatarKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$12;
                    Preview$lambda$12 = AvatarKt.Preview$lambda$12(z, function2, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$12;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AvatarKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$13;
                    Preview$lambda$13 = AvatarKt.Preview$lambda$13(z, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$13;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$12(boolean z, final Function2 function2, Composer composer, int i) {
        Composer composer2;
        ComposerKt.sourceInformation(composer, "C59@2075L382:Avatar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1706640656, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous> (Avatar.kt:59)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2021977662, "C:Avatar.kt#o4hur0");
            if (z) {
                composer.startReplaceGroup(2022004073);
                ComposerKt.sourceInformation(composer, "65@2337L49,65@2275L111");
                composer2 = composer;
                CoilAsyncImagePreviewKt.CoilAsyncImagePreview(R.drawable.debug_ic_avatar_placeholder, false, ComposableLambdaKt.rememberComposableLambda(233122, true, new Function2() { // from class: com.moneyfarm.ds.composables.AvatarKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Preview$lambda$12$lambda$11$lambda$10;
                        Preview$lambda$12$lambda$11$lambda$10 = AvatarKt.Preview$lambda$12$lambda$11$lambda$10(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                        return Preview$lambda$12$lambda$11$lambda$10;
                    }
                }, composer, 54), composer2, 384, 2);
                composer2.endReplaceGroup();
            } else {
                composer2 = composer;
                composer2.startReplaceGroup(2022148719);
                ComposerKt.sourceInformation(composer2, "69@2424L9");
                function2.invoke(composer2, 0);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$12$lambda$11$lambda$10(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C66@2359L9:Avatar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(233122, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous>.<anonymous>.<anonymous> (Avatar.kt:66)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void AvatarPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1347159174);
        ComposerKt.sourceInformation(startRestartGroup, "C(AvatarPreview)79@2596L182:Avatar.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1347159174, i, -1, "com.moneyfarm.ds.composables.AvatarPreview (Avatar.kt:78)");
            }
            Preview(false, ComposableSingletons$AvatarKt.INSTANCE.getLambda$1373909698$designSystem_playStoreRelease(), startRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AvatarKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AvatarPreview$lambda$14;
                    AvatarPreview$lambda$14 = AvatarKt.AvatarPreview$lambda$14(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AvatarPreview$lambda$14;
                }
            });
        }
    }

    public static final void AvatarPlaceholderPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1048794817);
        ComposerKt.sourceInformation(startRestartGroup, "C(AvatarPlaceholderPreview)91@2922L150:Avatar.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1048794817, i, -1, "com.moneyfarm.ds.composables.AvatarPlaceholderPreview (Avatar.kt:90)");
            }
            Preview(false, ComposableSingletons$AvatarKt.INSTANCE.m11487getLambda$2025510139$designSystem_playStoreRelease(), startRestartGroup, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AvatarKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AvatarPlaceholderPreview$lambda$15;
                    AvatarPlaceholderPreview$lambda$15 = AvatarKt.AvatarPlaceholderPreview$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AvatarPlaceholderPreview$lambda$15;
                }
            });
        }
    }

    public static final void AvatarGroupPreview(final List<String> imageUrls, Composer composer, final int i) {
        int i2;
        boolean z;
        Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
        Composer startRestartGroup = composer.startRestartGroup(-1098023817);
        ComposerKt.sourceInformation(startRestartGroup, "C(AvatarGroupPreview)N(imageUrls)102@3201L137,102@3162L176:Avatar.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(imageUrls) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1098023817, i2, -1, "com.moneyfarm.ds.composables.AvatarGroupPreview (Avatar.kt:101)");
            }
            List<String> list = imageUrls;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()) == null) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            Preview(z, ComposableLambdaKt.rememberComposableLambda(2071957947, true, new Function2() { // from class: com.moneyfarm.ds.composables.AvatarKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AvatarGroupPreview$lambda$17;
                    AvatarGroupPreview$lambda$17 = AvatarKt.AvatarGroupPreview$lambda$17(imageUrls, (Composer) obj, ((Integer) obj2).intValue());
                    return AvatarGroupPreview$lambda$17;
                }
            }, startRestartGroup, 54), startRestartGroup, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AvatarKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AvatarGroupPreview$lambda$18;
                    AvatarGroupPreview$lambda$18 = AvatarKt.AvatarGroupPreview$lambda$18(imageUrls, i, (Composer) obj, ((Integer) obj2).intValue());
                    return AvatarGroupPreview$lambda$18;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AvatarGroupPreview$lambda$17(List list, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C103@3211L121:Avatar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2071957947, i, -1, "com.moneyfarm.ds.composables.AvatarGroupPreview.<anonymous> (Avatar.kt:103)");
            }
            AvatarGroup(list, SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(100)), composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void AvatarGroupSinglePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2114649357);
        ComposerKt.sourceInformation(startRestartGroup, "C(AvatarGroupSinglePreview)115@3482L133:Avatar.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2114649357, i, -1, "com.moneyfarm.ds.composables.AvatarGroupSinglePreview (Avatar.kt:114)");
            }
            AvatarGroupPreview(CollectionsKt.listOf("https://cdn-test.moneyfarm.com/static/advisors/avatar-male-1-xl.png"), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AvatarKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AvatarGroupSinglePreview$lambda$19;
                    AvatarGroupSinglePreview$lambda$19 = AvatarKt.AvatarGroupSinglePreview$lambda$19(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AvatarGroupSinglePreview$lambda$19;
                }
            });
        }
    }

    public static final void AvatarGroupSinglePlaceholderPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-723020838);
        ComposerKt.sourceInformation(startRestartGroup, "C(AvatarGroupSinglePlaceholderPreview)126@3770L32:Avatar.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-723020838, i, -1, "com.moneyfarm.ds.composables.AvatarGroupSinglePlaceholderPreview (Avatar.kt:125)");
            }
            AvatarGroupPreview(CollectionsKt.listOf((Object) null), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AvatarKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AvatarGroupSinglePlaceholderPreview$lambda$20;
                    AvatarGroupSinglePlaceholderPreview$lambda$20 = AvatarKt.AvatarGroupSinglePlaceholderPreview$lambda$20(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AvatarGroupSinglePlaceholderPreview$lambda$20;
                }
            });
        }
    }

    public static final void AvatarGroupDoublePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1020714460);
        ComposerKt.sourceInformation(startRestartGroup, "C(AvatarGroupDoublePreview)133@3946L218:Avatar.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1020714460, i, -1, "com.moneyfarm.ds.composables.AvatarGroupDoublePreview (Avatar.kt:132)");
            }
            AvatarGroupPreview(CollectionsKt.listOf((Object[]) new String[]{"https://cdn-test.moneyfarm.com/static/advisors/avatar-male-1-xl.png", "https://cdn-test.moneyfarm.com/static/advisors/avatar-female-1-xl.png"}), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AvatarKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AvatarGroupDoublePreview$lambda$21;
                    AvatarGroupDoublePreview$lambda$21 = AvatarKt.AvatarGroupDoublePreview$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AvatarGroupDoublePreview$lambda$21;
                }
            });
        }
    }

    public static final void AvatarGroupDoublePlaceholderPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(786836067);
        ComposerKt.sourceInformation(startRestartGroup, "C(AvatarGroupDoublePlaceholderPreview)145@4319L38:Avatar.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(786836067, i, -1, "com.moneyfarm.ds.composables.AvatarGroupDoublePlaceholderPreview (Avatar.kt:144)");
            }
            AvatarGroupPreview(CollectionsKt.listOf((Object[]) new Void[]{null, null}), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AvatarKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AvatarGroupDoublePlaceholderPreview$lambda$22;
                    AvatarGroupDoublePlaceholderPreview$lambda$22 = AvatarKt.AvatarGroupDoublePlaceholderPreview$lambda$22(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AvatarGroupDoublePlaceholderPreview$lambda$22;
                }
            });
        }
    }

    public static final void AvatarGroupTriplePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(35916983);
        ComposerKt.sourceInformation(startRestartGroup, "C(AvatarGroupTriplePreview)152@4501L301:Avatar.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(35916983, i, -1, "com.moneyfarm.ds.composables.AvatarGroupTriplePreview (Avatar.kt:151)");
            }
            AvatarGroupPreview(CollectionsKt.listOf((Object[]) new String[]{"https://cdn-test.moneyfarm.com/static/advisors/avatar-male-1-xl.png", "https://cdn-test.moneyfarm.com/static/advisors/avatar-female-1-xl.png", "https://cdn-test.moneyfarm.com/static/advisors/avatar-male-2-xl.png"}), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AvatarKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AvatarGroupTriplePreview$lambda$23;
                    AvatarGroupTriplePreview$lambda$23 = AvatarKt.AvatarGroupTriplePreview$lambda$23(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AvatarGroupTriplePreview$lambda$23;
                }
            });
        }
    }

    public static final void AvatarGroupTriplePlaceholderPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2077685232);
        ComposerKt.sourceInformation(startRestartGroup, "C(AvatarGroupTriplePlaceholderPreview)165@4957L44:Avatar.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2077685232, i, -1, "com.moneyfarm.ds.composables.AvatarGroupTriplePlaceholderPreview (Avatar.kt:164)");
            }
            AvatarGroupPreview(CollectionsKt.listOf((Object[]) new Void[]{null, null, null}), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AvatarKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AvatarGroupTriplePlaceholderPreview$lambda$24;
                    AvatarGroupTriplePlaceholderPreview$lambda$24 = AvatarKt.AvatarGroupTriplePlaceholderPreview$lambda$24(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AvatarGroupTriplePlaceholderPreview$lambda$24;
                }
            });
        }
    }
}
