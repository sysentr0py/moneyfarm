package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.data.legacy.WizardComponent;
import com.moneyfarm.data.mappers.product.InvestmentStyleMapper;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.sections.thematics.flow.mappers.UIThemeMapper;
import com.moneyfarm.sections.thematics.models.Theme;
import com.moneyfarm.sections.thematics.models.ThemeType;
import com.moneyfarm.sections.thematics.models.UITheme;
import com.moneyfarm.sections.wizard.WizardManager;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: VMThemesSelect.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 /2\u00020\u0001:\u0002/0B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0014J\u0014\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00140!H\u0002J\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0014*\u0004\u0018\u00010\u0003H\u0002J\u0018\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014*\b\u0012\u0004\u0012\u00020\u001a0\u0014H\u0002J\u0012\u0010%\u001a\u0004\u0018\u00010\u001a2\u0006\u0010&\u001a\u00020#H\u0002J\u0014\u0010'\u001a\u00020\u00032\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0012J\u0016\u0010-\u001a\u00020\u00032\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014H\u0002J\u000e\u0010.\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u0003R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00148F¢\u0006\f\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001b\u0010\u0018¨\u00061"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMThemesSelect;", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "keyPrefix", "", "wizardFlowInfo", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;", "component", "Lcom/moneyfarm/data/legacy/WizardComponent;", "manager", "Lcom/moneyfarm/sections/wizard/WizardManager;", "investmentStyleMapper", "Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent$WizardFlowInfo;Lcom/moneyfarm/data/legacy/WizardComponent;Lcom/moneyfarm/sections/wizard/WizardManager;Lcom/moneyfarm/data/mappers/product/InvestmentStyleMapper;)V", "uiThemeMapper", "Lcom/moneyfarm/sections/thematics/flow/mappers/UIThemeMapper;", "initValidator", "Lkotlin/Function0;", "", VMThemesSelect.THEMES_STORAGE_KEY, "", "getSelectedThemes$annotations", "()V", "getSelectedThemes", "()Ljava/util/List;", "availableThemes", "Lcom/moneyfarm/sections/thematics/models/Theme;", "getAvailableThemes", "availableThemes$delegate", "Lkotlin/Lazy;", "getThemes", "Lcom/moneyfarm/sections/thematics/models/UITheme;", "lazyGetThemes", "Lkotlin/Lazy;", "deserializeThemeList", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMThemesSelect$WizardThemesSelect;", "themesOrderList", "mapTheme", "wizardTHeme", "setThemesListAsSelected", "addedThemes", "setThemeSelection", "", "themeId", "selected", "putThemesIntoStorage", "isThemeSelected", "Companion", "WizardThemesSelect", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class VMThemesSelect extends VMComponent {
    private static final String THEMES_PARAMS_KEY = "themes";
    private static final String THEMES_STORAGE_KEY = "selectedThemes";

    /* renamed from: availableThemes$delegate, reason: from kotlin metadata */
    private final Lazy availableThemes;
    private final InvestmentStyleMapper investmentStyleMapper;
    private final UIThemeMapper uiThemeMapper;
    public static final int $stable = 8;

    public static /* synthetic */ void getSelectedThemes$annotations() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMThemesSelect(String keyPrefix, VMComponent.WizardFlowInfo wizardFlowInfo, WizardComponent component, WizardManager manager, InvestmentStyleMapper investmentStyleMapper) {
        super(keyPrefix, wizardFlowInfo, component, manager);
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        Intrinsics.checkNotNullParameter(wizardFlowInfo, "wizardFlowInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(investmentStyleMapper, "investmentStyleMapper");
        this.investmentStyleMapper = investmentStyleMapper;
        this.uiThemeMapper = new UIThemeMapper();
        setValidator(initValidator());
        this.availableThemes = lazyGetThemes();
    }

    @Override // com.moneyfarm.sections.wizard.viewmodels.VMComponent
    public Function0<Boolean> initValidator() {
        return new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMThemesSelect$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean initValidator$lambda$0;
                initValidator$lambda$0 = VMThemesSelect.initValidator$lambda$0(VMThemesSelect.this);
                return Boolean.valueOf(initValidator$lambda$0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initValidator$lambda$0(VMThemesSelect vMThemesSelect) {
        return (vMThemesSelect.getComponent().isMandatory() && vMThemesSelect.getSelectedThemes().isEmpty()) ? false : true;
    }

    public final List<String> getSelectedThemes() {
        Object value = getManager().getValue(getKey(THEMES_STORAGE_KEY));
        List<String> list = value instanceof List ? (List) value : null;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final List<Theme> getAvailableThemes() {
        return (List) this.availableThemes.getValue();
    }

    public final List<UITheme> getThemes() {
        List<Theme> availableThemes = getAvailableThemes();
        UIThemeMapper uIThemeMapper = this.uiThemeMapper;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(availableThemes, 10));
        Iterator<T> it = availableThemes.iterator();
        while (it.hasNext()) {
            arrayList.add(uIThemeMapper.mapFrom((Theme) it.next()));
        }
        return arrayList;
    }

    private final Lazy<List<Theme>> lazyGetThemes() {
        return LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMThemesSelect$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List lazyGetThemes$lambda$5;
                lazyGetThemes$lambda$5 = VMThemesSelect.lazyGetThemes$lambda$5(VMThemesSelect.this);
                return lazyGetThemes$lambda$5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List lazyGetThemes$lambda$5(VMThemesSelect vMThemesSelect) {
        String str;
        Object m22924constructorimpl;
        SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
        Object param = vMThemesSelect.getParam(THEMES_PARAMS_KEY);
        if (param == null || (str = Reflection.getOrCreateKotlinClass(param.getClass()).getSimpleName()) == null) {
            str = AbstractJsonLexerKt.NULL;
        }
        String str2 = str;
        try {
            Result.Companion companion = Result.INSTANCE;
            Json kotlinxJson = serializationUtils.getKotlinxJson();
            m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.encodeToString(BuiltinSerializersKt.getNullable(SerializersKt.noCompiledSerializer(kotlinxJson.getSerializersModule(), Reflection.getOrCreateKotlinClass(Object.class))), param));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
        if (m22927exceptionOrNullimpl != null) {
            String json = SerializationUtils.INSTANCE.getGson().toJson(param);
            SerializationLoggingUtils.log$default(SerializationLoggingUtils.INSTANCE, SerializationLoggingUtils.Operation.Serialization, str2, m22927exceptionOrNullimpl, null, json, null, 40, null);
            Intrinsics.checkNotNullExpressionValue(json, "also(...)");
            m22924constructorimpl = json;
        }
        List<WizardThemesSelect> deserializeThemeList = vMThemesSelect.deserializeThemeList((String) m22924constructorimpl);
        ArrayList arrayList = new ArrayList();
        for (Object obj : deserializeThemeList) {
            if (((WizardThemesSelect) obj).getSelected()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((WizardThemesSelect) it.next()).getId());
        }
        vMThemesSelect.getManager().setValue(vMThemesSelect.getKey(THEMES_PARAMS_KEY), CollectionsKt.toList(CollectionsKt.toSet(arrayList3)));
        ArrayList arrayList4 = new ArrayList();
        Iterator<T> it2 = deserializeThemeList.iterator();
        while (it2.hasNext()) {
            Theme mapTheme = vMThemesSelect.mapTheme((WizardThemesSelect) it2.next());
            if (mapTheme != null) {
                arrayList4.add(mapTheme);
            }
        }
        return vMThemesSelect.themesOrderList(arrayList4);
    }

    private final List<WizardThemesSelect> deserializeThemeList(String str) {
        Object m22924constructorimpl;
        if (str != null) {
            SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
            Type type = new TypeToken<List<? extends WizardThemesSelect>>() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMThemesSelect$deserializeThemeList$lambda$6$$inlined$deserializeWithFallback$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            try {
                Result.Companion companion = Result.INSTANCE;
                Json kotlinxJson = serializationUtils.getKotlinxJson();
                m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.decodeFromString(new ArrayListSerializer(SerializersKt.noCompiledSerializer(kotlinxJson.getSerializersModule(), Reflection.getOrCreateKotlinClass(WizardThemesSelect.class))), str));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
            }
            Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
            if (m22927exceptionOrNullimpl != null) {
                Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(str, type);
                SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
                SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
                String simpleName = Reflection.getOrCreateKotlinClass(List.class).getSimpleName();
                if (simpleName == null) {
                    simpleName = "Unknown";
                }
                SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl, null, fromJson, null, 40, null);
                m22924constructorimpl = fromJson;
            }
            List<WizardThemesSelect> list = (List) m22924constructorimpl;
            if (list != null) {
                return list;
            }
        }
        return CollectionsKt.emptyList();
    }

    private final List<Theme> themesOrderList(List<Theme> list) {
        List<String> emptyList;
        Feature.ThematicSortedThemes.SortedThemesContract sortedThemesContract = (Feature.ThematicSortedThemes.SortedThemesContract) FeatureProviders.INSTANCE.getBehaviourConfigOrNull(new Feature.ThematicSortedThemes(), Reflection.getOrCreateKotlinClass(Feature.ThematicSortedThemes.SortedThemesContract.class));
        if (sortedThemesContract == null || (emptyList = sortedThemesContract.getThemes()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        List<Theme> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Theme) it.next()).getId());
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.size() != emptyList.size() || !Intrinsics.areEqual(CollectionsKt.toSet(emptyList), CollectionsKt.toSet(arrayList2))) {
            emptyList = CollectionsKt.emptyList();
        }
        Iterable<IndexedValue> withIndex = CollectionsKt.withIndex(emptyList);
        final LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(withIndex, 10)), 16));
        for (IndexedValue indexedValue : withIndex) {
            Pair pair = TuplesKt.to(indexedValue.component2(), Integer.valueOf(indexedValue.getIndex()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        final Comparator nullsLast = ComparisonsKt.nullsLast(ComparisonsKt.naturalOrder());
        return CollectionsKt.sortedWith(list2, new Comparator() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMThemesSelect$themesOrderList$$inlined$sortByList$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return nullsLast.compare((Integer) linkedHashMap.get(((Theme) t).getId()), (Integer) linkedHashMap.get(((Theme) t2).getId()));
            }
        });
    }

    private final Theme mapTheme(WizardThemesSelect wizardTHeme) {
        ThemeType fromId = ThemeType.INSTANCE.fromId(wizardTHeme.getId());
        if (fromId != null) {
            return new Theme(wizardTHeme.getId(), fromId, this.investmentStyleMapper.mapFrom(wizardTHeme.getInvestmentStyle()) == InvestmentStyleEntity.ESG);
        }
        return null;
    }

    public final String setThemesListAsSelected(List<String> addedThemes) {
        Intrinsics.checkNotNullParameter(addedThemes, "addedThemes");
        return putThemesIntoStorage(addedThemes);
    }

    public final void setThemeSelection(String themeId, boolean selected) {
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        List<String> mutableList = CollectionsKt.toMutableList((Collection) getSelectedThemes());
        mutableList.remove(themeId);
        if (selected) {
            mutableList.add(themeId);
        }
        putThemesIntoStorage(mutableList);
    }

    private final String putThemesIntoStorage(List<String> addedThemes) {
        return getManager().setValue(getKey(THEMES_STORAGE_KEY), addedThemes);
    }

    public final boolean isThemeSelected(String themeId) {
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        return getSelectedThemes().contains(themeId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VMThemesSelect.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/wizard/viewmodels/components/VMThemesSelect$WizardThemesSelect;", "Ljava/io/Serializable;", "id", "", "selected", "", "investmentStyle", "Lcom/moneyfarm/data/enum/InvestmentStyle;", "<init>", "(Ljava/lang/String;ZLcom/moneyfarm/data/enum/InvestmentStyle;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getSelected$annotations", "getSelected", "()Z", "getInvestmentStyle$annotations", "getInvestmentStyle", "()Lcom/moneyfarm/data/enum/InvestmentStyle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class WizardThemesSelect implements Serializable {

        @SerializedName("id")
        private final String id;

        @SerializedName("investmentStyle")
        private final InvestmentStyle investmentStyle;

        @SerializedName("selected")
        private final boolean selected;

        @SerialName("id")
        public static /* synthetic */ void getId$annotations() {
        }

        @SerialName("investmentStyle")
        public static /* synthetic */ void getInvestmentStyle$annotations() {
        }

        @SerialName("selected")
        public static /* synthetic */ void getSelected$annotations() {
        }

        public WizardThemesSelect(String id, boolean z, InvestmentStyle investmentStyle) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            this.id = id;
            this.selected = z;
            this.investmentStyle = investmentStyle;
        }

        public final String getId() {
            return this.id;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        public final InvestmentStyle getInvestmentStyle() {
            return this.investmentStyle;
        }
    }
}
