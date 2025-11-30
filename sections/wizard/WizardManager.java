package com.moneyfarm.sections.wizard;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.reflect.TypeToken;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.data.legacy.Nationality;
import com.moneyfarm.data.legacy.TaxCountry;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardAction;
import com.moneyfarm.data.legacy.WizardBreadcrumb;
import com.moneyfarm.data.legacy.WizardCallback;
import com.moneyfarm.data.legacy.WizardEntryPoint;
import com.moneyfarm.data.legacy.WizardEvent;
import com.moneyfarm.data.legacy.WizardNotification;
import com.moneyfarm.data.legacy.WizardStep;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.router.RouteUtils;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.pension.add.AddPensionActivity;
import com.moneyfarm.sections.wizard.WizardFlowActivity;
import com.moneyfarm.sections.wizard.pages.AbsPage;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.VMGroup;
import com.moneyfarm.sections.wizard.viewmodels.components.VMNotification;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import com.rudderstack.android.sdk.core.MessageType;
import com.salesforce.marketingcloud.UrlHandler;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import io.sentry.rrweb.RRWebBreadcrumbEvent;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import org.apache.commons.text.StringSubstitutor;

/* compiled from: WizardManager.kt */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u008b\u00012\u00020\u0001:\u0004\u008b\u0001\u008c\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\rJ\n\u0010\u0013\u001a\u0004\u0018\u00010\rH\u0002J\u0012\u0010\u0014\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0002J\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016J\u0016\u0010\u0019\u001a\u00020\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\b\u0010 \u001a\u0004\u0018\u00010\u001dJ\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001cJ$\u0010(\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00100'0%0\u001cJ+\u0010-\u001a\u00020\u00102#\u0010.\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0010\u0018\u00010'J\u0010\u0010/\u001a\u0004\u0018\u00010\u00012\u0006\u0010,\u001a\u00020\rJ\u0018\u00100\u001a\u00020\r2\u0006\u0010,\u001a\u00020\r2\b\u00101\u001a\u0004\u0018\u00010\u0001J\u0006\u00104\u001a\u00020\u0010J\u0006\u00105\u001a\u000206J\u0006\u00108\u001a\u00020\u0010J\u0006\u00109\u001a\u000206J\u001e\u0010:\u001a\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020;\u0018\u00010%2\u0006\u0010<\u001a\u00020\u001dH\u0002J\u001a\u0010J\u001a\u00020\u00102\b\u0010K\u001a\u0004\u0018\u00010\r2\b\u0010L\u001a\u0004\u0018\u00010\rJ\u001a\u0010M\u001a\u0002062\b\u0010K\u001a\u0004\u0018\u00010\r2\b\u0010L\u001a\u0004\u0018\u00010\rJ\u001c\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0>2\u0006\u0010O\u001a\u000206H\u0002J$\u0010P\u001a\u0004\u0018\u00010\r2\u0006\u0010O\u001a\u0002062\b\u0010K\u001a\u0004\u0018\u00010\r2\b\u0010L\u001a\u0004\u0018\u00010\rJ,\u0010Q\u001a\u00020\u00102\u0006\u0010O\u001a\u0002062\b\u0010K\u001a\u0004\u0018\u00010\r2\b\u0010L\u001a\u0004\u0018\u00010\r2\b\u00101\u001a\u0004\u0018\u00010\rJ\u0012\u0010R\u001a\u00020\u00102\n\u0010S\u001a\u0006\u0012\u0002\b\u00030\u0016J\u001c\u0010T\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010C\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0\u0016\u0018\u00010%J$\u0010U\u001a\u00020\u00102\u001c\u0010V\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010C\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0\u0016\u0018\u00010%J\u001c\u0010W\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0\u0016\u0018\u00010%J$\u0010X\u001a\u00020\u00102\u001c\u0010Y\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0\u0016\u0018\u00010%J\u000e\u0010Z\u001a\u00020\u00102\u0006\u0010[\u001a\u00020\\J\u0014\u0010Z\u001a\u00020\u00102\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\\0\u0016J\u001a\u0010^\u001a\u00020\u00102\u0010\u0010]\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010_\u0018\u00010\u0016H\u0002J\u001a\u0010`\u001a\u00020\u00102\u0010\u0010]\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010_\u0018\u00010\u0016H\u0002J$\u0010a\u001a\u00020\u00102\u0006\u0010b\u001a\u00020\r2\b\u0010c\u001a\u0004\u0018\u00010\r2\b\u0010d\u001a\u0004\u0018\u00010\rH\u0002J\u001a\u0010e\u001a\u00020\u00102\u0010\u0010]\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010_\u0018\u00010\u0016H\u0002J,\u0010f\u001a\u00020\u00102\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0014\u0010k\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010lJ,\u0010m\u001a\u00020\u00102\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0lH\u0002JF\u0010n\u001a\u00020\u00102\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\b\u0010f\u001a\u0004\u0018\u00010o2\u000e\u0010p\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0lH\u0002Jx\u0010q\u001a\u00020\u00102\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0006\u0010f\u001a\u00020o2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0l2\u0012\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0l2\b\u0010s\u001a\u0004\u0018\u00010t2\u0016\u0010u\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010lH\u0002JV\u0010q\u001a\u00020\u00102\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0006\u0010f\u001a\u00020o2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0l2\u0012\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0lH\u0002J\u008c\u0001\u0010v\u001a\u00020\u00102\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0006\u0010f\u001a\u00020o2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010d\u001a\u0004\u0018\u00010\r2\b\u0010w\u001a\u0004\u0018\u00010\r2\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0l2\u0012\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0l2\b\u0010s\u001a\u0004\u0018\u00010t2\u0016\u0010u\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010lH\u0002J\\\u0010x\u001a\u00020\u00102\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0006\u0010f\u001a\u00020o2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010y\u001a\u00020z2\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0l2\u0012\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0lJR\u0010{\u001a\u00020\u00102(\b\u0002\u0010|\u001a\"\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00100'0%\u0018\u00010\u00162\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u001d2\u0012\b\u0002\u0010}\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010~\u0018\u00010\u0016H\u0002J]\u0010\u007f\u001a\u00020\u00102\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0006\u0010f\u001a\u00020o2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010y\u001a\u00020z2\u0006\u0010<\u001a\u00020\u001d2\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0l2\t\b\u0002\u0010\u0080\u0001\u001a\u000206H\u0002JS\u0010\u0081\u0001\u001a\u00020\u00102\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0006\u0010f\u001a\u00020o2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010y\u001a\u00020z2\u0006\u0010<\u001a\u00020\u001d2\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0lH\u0002JS\u0010\u0082\u0001\u001a\u00020\u00102\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0006\u0010f\u001a\u00020o2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010y\u001a\u00020z2\u0006\u0010<\u001a\u00020\u001d2\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0lH\u0002Jj\u0010\u0083\u0001\u001a\u00020\u00102\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0006\u0010f\u001a\u00020o2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010y\u001a\u00020z2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010&2\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0l2\u0012\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0lH\u0002Jj\u0010\u0085\u0001\u001a\u00020\u00102\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0006\u0010f\u001a\u00020o2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010y\u001a\u00020z2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010&2\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0l2\u0012\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0lH\u0002J\u001b\u0010\u0086\u0001\u001a\u0002062\u0006\u0010g\u001a\u00020h2\b\u0010w\u001a\u0004\u0018\u00010\rH\u0002Jq\u0010\u0087\u0001\u001a\u00020\u00102\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0006\u0010f\u001a\u00020o2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010y\u001a\u00020z2\u0007\u0010\u0084\u0001\u001a\u00020&2\u0007\u0010\u0088\u0001\u001a\u0002062\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0l2\u0012\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0lH\u0002J4\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010\u00162$\u0010|\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00100'0%0\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010$\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00100'0%0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010)\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0010\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u001003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00107\u001a\b\u0012\u0004\u0012\u00020\u001003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010>X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0>X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0>X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010B\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010C\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0\u0016\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010D\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0\u0016\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010F\u001a\b\u0012\u0004\u0012\u00020\r0GX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u008d\u0001"}, d2 = {"Lcom/moneyfarm/sections/wizard/WizardManager;", "", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "lifecycleScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "<init>", "(Lcom/moneyfarm/core/Datamanager;Landroidx/lifecycle/LifecycleCoroutineScope;Lcom/moneyfarm/ds/delegators/AppRouter;)V", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "mFlowTitle", "", "getFlowTitle", "setFlowTitle", "", "title", "mStepTitle", "getStepTitle", "setStepTitle", "mBreadcrumbs", "", "Lcom/moneyfarm/data/legacy/WizardBreadcrumb;", "getBreadcrumbs", "setBreadcrumbs", SentryBaseEvent.JsonKeys.BREADCRUMBS, "mGroups", "", "Lcom/moneyfarm/sections/wizard/viewmodels/VMGroup;", "getGroups", "mGroup", "getGroup", "mNotifications", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMNotification;", "getNotifications", "mActions", "Lkotlin/Pair;", "Lcom/moneyfarm/data/legacy/WizardAction;", "Lkotlin/Function1;", "getActions", "mDependenciesObserver", "Lkotlin/ParameterName;", "name", "key", "setDependenciesObserver", "observer", "getValue", "setValue", "value", "mOnNextGroup", "Lkotlin/Function0;", "onNextGroup", "hasNextGroup", "", "mOnPrevGroup", "onPrevGroup", "hasPrevGroup", "getProgress", "", "group", "mStorage", "", "mTaxCountryIdentifierKey", "mIdentifiers", "mTempIdentifiers", "mCountries", "Lcom/moneyfarm/data/legacy/Nationality;", "mTaxCountries", "Lcom/moneyfarm/data/legacy/TaxCountry;", "mNotifiedWarnings", "", "mCallbackIndexNext", "mCallbackIndexPrev", "setTaxCountryIdentifier", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "identifierType", "isTaxCountryIdentifier", "getIdentifiers", "temp", "getIdentifier", "setIdentifier", "confirmTempIdentifiers", "items", "getCountries", "setCountries", "countries", "getTaxCountries", "setTaxCountries", "taxCountries", MessageType.TRACK, "event", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "events", "trackActionEvents", "Lcom/moneyfarm/data/legacy/WizardEvent;", "trackGroupEvents", "trackGroupStartedEvent", "wizardId", "flowId", AddPensionActivity.STEP_ID, "trackStepEvents", "start", "parent", "Lcom/moneyfarm/sections/wizard/WizardFlowActivity$WizardFlowFragment;", "wizard", "Lcom/moneyfarm/data/legacy/Wizard$Type;", "queryParams", "", "loadFlows", "handleFlowsResponse", "Lcom/moneyfarm/data/legacy/WizardEntryPoint;", RRWebBreadcrumbEvent.EVENT_TAG, "loadStep", "additionalParams", "paramsStrategy", "Lcom/moneyfarm/data/legacy/Wizard$ParamsStrategy;", "newParams", "continueFlow", "url", "handleStepResponse", AnalyticsPropertyKeys.STEP, "Lcom/moneyfarm/data/legacy/WizardStep;", "setParams", "actions", "notifications", "Lcom/moneyfarm/data/legacy/WizardNotification;", "handleGroup", "setPage", "nextGroup", "prevGroup", "nextStep", UrlHandler.ACTION, "prevStep", "handleUrl", "handleAction", "isNext", "sortActions", "Lcom/moneyfarm/sections/wizard/WizardManager$WizardActionsWrapper;", "Companion", "WizardActionsWrapper", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class WizardManager {
    private final AppRouter appRouter;
    private final Datamanager datamanager;
    private final LifecycleCoroutineScope lifecycleScope;
    private final List<Pair<WizardAction, Function1<WizardAction, Unit>>> mActions;
    private List<WizardBreadcrumb> mBreadcrumbs;
    private int mCallbackIndexNext;
    private int mCallbackIndexPrev;
    private Pair<Nationality, ? extends List<Nationality>> mCountries;
    private Function1<? super String, Unit> mDependenciesObserver;
    private String mFlowTitle;
    private VMGroup mGroup;
    private List<VMGroup> mGroups;
    private final Map<String, String> mIdentifiers;
    private final List<VMNotification> mNotifications;
    private final Set<String> mNotifiedWarnings;
    private Function0<Unit> mOnNextGroup;
    private Function0<Unit> mOnPrevGroup;
    private String mStepTitle;
    private final Map<String, Object> mStorage;
    private Pair<TaxCountry, ? extends List<TaxCountry>> mTaxCountries;
    private String mTaxCountryIdentifierKey;
    private final Map<String, String> mTempIdentifiers;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex ParamRegex = new Regex("\\$\\{.*?\\}");

    /* compiled from: WizardManager.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WizardAction.Type.values().length];
            try {
                iArr[WizardAction.Type.Primary.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WizardAction.Type.Secondary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WizardAction.Type.Previous.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public WizardManager(Datamanager datamanager, LifecycleCoroutineScope lifecycleScope, AppRouter appRouter) {
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        this.datamanager = datamanager;
        this.lifecycleScope = lifecycleScope;
        this.appRouter = appRouter;
        this.mFlowTitle = "";
        this.mGroups = new ArrayList();
        this.mNotifications = new ArrayList();
        this.mActions = new ArrayList();
        this.mOnNextGroup = new Function0() { // from class: com.moneyfarm.sections.wizard.WizardManager$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        };
        this.mOnPrevGroup = new Function0() { // from class: com.moneyfarm.sections.wizard.WizardManager$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        };
        this.mStorage = new LinkedHashMap();
        this.mTaxCountryIdentifierKey = "";
        this.mIdentifiers = new LinkedHashMap();
        this.mTempIdentifiers = new LinkedHashMap();
        this.mNotifiedWarnings = new LinkedHashSet();
    }

    public final Datamanager getDatamanager() {
        return this.datamanager;
    }

    /* compiled from: WizardManager.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J9\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2'\b\u0002\u0010\u000f\u001a!\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/wizard/WizardManager$Companion;", "", "<init>", "()V", "ParamRegex", "Lkotlin/text/Regex;", "notifyError", "", "parent", "Lcom/moneyfarm/sections/wizard/WizardFlowActivity$WizardFlowFragment;", "error", "Lcom/moneyfarm/data/network/model/MfError;", "explodeParams", "", "url", "getValue", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "key", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void notifyError$default(Companion companion, WizardFlowActivity.WizardFlowFragment wizardFlowFragment, MfError mfError, int i, Object obj) {
            if ((i & 2) != 0) {
                mfError = null;
            }
            companion.notifyError(wizardFlowFragment, mfError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void notifyError(WizardFlowActivity.WizardFlowFragment parent, MfError error) {
            parent.setLoading(false);
            MfAlertUtils.INSTANCE.showError(parent.getActivity(), error);
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ String explodeParams$default(Companion companion, String str, Function1 function1, int i, Object obj) {
            if ((i & 2) != 0) {
                function1 = null;
            }
            return companion.explodeParams(str, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String explodeParams(String url, Function1<? super String, ? extends Object> getValue) {
            String str;
            String obj;
            String value;
            if (getValue == null) {
                return url;
            }
            String str2 = url;
            if (WizardManager.ParamRegex.containsMatchIn(str2)) {
                MatchResult find$default = Regex.find$default(WizardManager.ParamRegex, str2, 0, 2, null);
                String str3 = (find$default == null || (value = find$default.getValue()) == null) ? "" : value;
                Companion companion = WizardManager.INSTANCE;
                Object invoke = getValue.invoke(str3);
                String str4 = (invoke == null || (obj = invoke.toString()) == null) ? "" : obj;
                str = url;
                url = companion.explodeParams(StringsKt.replaceFirst$default(str, str3, str4, false, 4, (Object) null), getValue);
            } else {
                str = url;
            }
            return url == null ? str : url;
        }
    }

    /* renamed from: getFlowTitle, reason: from getter */
    public final String getMFlowTitle() {
        return this.mFlowTitle;
    }

    public final void setFlowTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.mFlowTitle = title;
    }

    /* renamed from: getStepTitle, reason: from getter */
    private final String getMStepTitle() {
        return this.mStepTitle;
    }

    private final void setStepTitle(String title) {
        this.mStepTitle = title;
    }

    public final List<WizardBreadcrumb> getBreadcrumbs() {
        return this.mBreadcrumbs;
    }

    private final void setBreadcrumbs(List<WizardBreadcrumb> breadcrumbs) {
        this.mBreadcrumbs = breadcrumbs;
    }

    public final List<VMGroup> getGroups() {
        return this.mGroups;
    }

    /* renamed from: getGroup, reason: from getter */
    public final VMGroup getMGroup() {
        return this.mGroup;
    }

    public final List<VMNotification> getNotifications() {
        return this.mNotifications;
    }

    public final List<Pair<WizardAction, Function1<WizardAction, Unit>>> getActions() {
        return this.mActions;
    }

    public final void setDependenciesObserver(Function1<? super String, Unit> observer) {
        this.mDependenciesObserver = observer;
    }

    public final Object getValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mStorage.get(key);
    }

    public final String setValue(String key, Object value) {
        Function1<? super String, Unit> function1;
        Intrinsics.checkNotNullParameter(key, "key");
        Object value2 = getValue(key);
        this.mStorage.put(key, value);
        if (!Intrinsics.areEqual(value2, getValue(key)) && (function1 = this.mDependenciesObserver) != null) {
            function1.invoke(key);
        }
        return key;
    }

    public final void onNextGroup() {
        this.mOnNextGroup.invoke();
    }

    public final boolean hasNextGroup() {
        Object obj;
        List<VMGroup> list = this.mGroups;
        Iterator<T> it = list.subList(CollectionsKt.indexOf((List<? extends VMGroup>) list, this.mGroup), this.mGroups.size()).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((VMGroup) obj).hasNext(this.mGroups)) {
                break;
            }
        }
        return obj != null;
    }

    public final void onPrevGroup() {
        this.mOnPrevGroup.invoke();
    }

    public final boolean hasPrevGroup() {
        Object obj;
        List<VMGroup> list = this.mGroups;
        Iterator<T> it = list.subList(0, CollectionsKt.indexOf((List<? extends VMGroup>) list, this.mGroup) + 1).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((VMGroup) obj).hasPrev(this.mGroups)) {
                break;
            }
        }
        return obj != null;
    }

    private final Pair<Integer, Integer> getProgress(VMGroup group) {
        VMComponent vMComponent;
        int i;
        VMComponent vMComponent2;
        VMComponent vMComponent3;
        if (group.getComponents().size() != 1 || (vMComponent = (VMComponent) CollectionsKt.firstOrNull((List) group.getComponents())) == null || !vMComponent.supportsProgress() || this.mGroups.size() < 2) {
            return null;
        }
        List<VMGroup> list = this.mGroups;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (VMGroup vMGroup : list) {
                if (vMGroup.getComponents().size() > 1 || !vMGroup.isValidForProgress()) {
                    return null;
                }
            }
        }
        List<VMGroup> list2 = this.mGroups;
        int i2 = 0;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (VMGroup vMGroup2 : list2) {
                if (vMGroup2.getComponents().size() == 1 && (vMComponent2 = (VMComponent) CollectionsKt.firstOrNull((List) vMGroup2.getComponents())) != null && vMComponent2.supportsProgress() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i == 1) {
            return null;
        }
        int indexOf = this.mGroups.indexOf(group);
        List<VMGroup> list3 = this.mGroups;
        List<VMGroup> subList = list3.subList(0, list3.indexOf(group));
        if (!(subList instanceof Collection) || !subList.isEmpty()) {
            for (VMGroup vMGroup3 : subList) {
                if (vMGroup3.getComponents().size() == 0 || (vMComponent3 = (VMComponent) CollectionsKt.firstOrNull((List) vMGroup3.getComponents())) == null || !vMComponent3.supportsProgress()) {
                    i2++;
                    if (i2 < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return TuplesKt.to(Integer.valueOf(indexOf - i2), Integer.valueOf(i));
    }

    public final void setTaxCountryIdentifier(String countryCode, String identifierType) {
        this.mTaxCountryIdentifierKey = countryCode + "_" + identifierType;
    }

    public final boolean isTaxCountryIdentifier(String countryCode, String identifierType) {
        return Intrinsics.areEqual(this.mTaxCountryIdentifierKey, countryCode + "_" + identifierType);
    }

    private final Map<String, String> getIdentifiers(boolean temp) {
        return temp ? this.mTempIdentifiers : this.mIdentifiers;
    }

    public final String getIdentifier(boolean temp, String countryCode, String identifierType) {
        if (!temp) {
            return getIdentifiers(false).get(countryCode + "_" + identifierType);
        }
        if (getIdentifiers(true).get(countryCode + "_" + identifierType) == null) {
            setIdentifier(true, countryCode, identifierType, getIdentifiers(false).get(countryCode + "_" + identifierType));
        }
        return getIdentifiers(true).get(countryCode + "_" + identifierType);
    }

    public final void setIdentifier(boolean temp, String countryCode, String identifierType, String value) {
        if (value == null || value.length() == 0) {
            getIdentifiers(temp).remove(countryCode + "_" + identifierType);
            return;
        }
        getIdentifiers(temp).put(countryCode + "_" + identifierType, value);
    }

    public final void confirmTempIdentifiers(List<?> items) {
        TaxCountry taxCountry;
        List<TaxCountry.Identifier> identifiers;
        Intrinsics.checkNotNullParameter(items, "items");
        for (Object obj : items) {
            if (obj instanceof Nationality) {
                Nationality nationality = (Nationality) obj;
                Nationality.Identifier[] identifiers2 = nationality.getIdentifiers();
                if (identifiers2 != null) {
                    for (Nationality.Identifier identifier : identifiers2) {
                        setIdentifier(false, nationality.getIso(), identifier.getType(), nationality.isValid(identifier) ? identifier.getValue() : null);
                    }
                }
            } else if ((obj instanceof TaxCountry) && (identifiers = (taxCountry = (TaxCountry) obj).getIdentifiers()) != null) {
                for (TaxCountry.Identifier identifier2 : identifiers) {
                    setIdentifier(false, taxCountry.getCode(), identifier2.getType(), identifier2.isValid() ? identifier2.getValue() : null);
                }
            }
        }
        getIdentifiers(true).clear();
    }

    public final Pair<Nationality, List<Nationality>> getCountries() {
        return this.mCountries;
    }

    public final void setCountries(Pair<Nationality, ? extends List<Nationality>> countries) {
        this.mCountries = countries;
    }

    public final Pair<TaxCountry, List<TaxCountry>> getTaxCountries() {
        return this.mTaxCountries;
    }

    public final void setTaxCountries(Pair<TaxCountry, ? extends List<TaxCountry>> taxCountries) {
        this.mTaxCountries = taxCountries;
    }

    public final void track(ITrackableEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Trackers.INSTANCE.trackEvent(event);
    }

    public final void track(List<? extends ITrackableEvent> events) {
        Intrinsics.checkNotNullParameter(events, "events");
        Iterator<T> it = events.iterator();
        while (it.hasNext()) {
            Trackers.INSTANCE.trackEvent((ITrackableEvent) it.next());
        }
    }

    private final void trackActionEvents(List<WizardEvent> events) {
        List filterNotNull;
        if (events == null || (filterNotNull = CollectionsKt.filterNotNull(events)) == null) {
            return;
        }
        List list = filterNotNull;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new TrackableEvent.WizardEventAction((WizardEvent) it.next()));
        }
        track(arrayList);
    }

    private final void trackGroupEvents(List<WizardEvent> events) {
        List filterNotNull;
        if (events == null || (filterNotNull = CollectionsKt.filterNotNull(events)) == null) {
            return;
        }
        List list = filterNotNull;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new TrackableEvent.WizardEventGroup((WizardEvent) it.next()));
        }
        track(arrayList);
    }

    private final void trackGroupStartedEvent(String wizardId, String flowId, String stepId) {
        String str = wizardId + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + flowId + InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER + stepId + "-started-group1";
        track(new TrackableEvent.WizardEventGroup(new WizardEvent(str, "wizard-" + wizardId, str, (Map) null, 8, (DefaultConstructorMarker) null)));
    }

    private final void trackStepEvents(List<WizardEvent> events) {
        List filterNotNull;
        if (events == null || (filterNotNull = CollectionsKt.filterNotNull(events)) == null) {
            return;
        }
        List list = filterNotNull;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new TrackableEvent.WizardEventStep((WizardEvent) it.next()));
        }
        track(arrayList);
    }

    public final void start(WizardFlowActivity.WizardFlowFragment parent, Wizard.Type wizard, Map<String, String> queryParams) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(wizard, "wizard");
        loadFlows(parent, wizard, wizard.getQueryParams(queryParams));
    }

    private final void loadFlows(WizardFlowActivity.WizardFlowFragment parent, Wizard.Type wizard, Map<String, String> queryParams) {
        parent.setLoading(true);
        BuildersKt__Builders_commonKt.launch$default(this.lifecycleScope, null, null, new WizardManager$loadFlows$1(this, parent, wizard, queryParams, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleFlowsResponse$lambda$23(WizardFlowActivity.WizardFlowFragment wizardFlowFragment, UserEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wizardFlowFragment.finishActivity();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleFlowsResponse(final WizardFlowActivity.WizardFlowFragment parent, Wizard.Type wizard, WizardEntryPoint start, List<WizardBreadcrumb> breadcrumb, Map<String, String> queryParams) {
        Object obj;
        Pair pair;
        if (start == null || breadcrumb == null) {
            parent.setLoading(false);
            MfAbsFragment.updateMe$default(parent, null, new Function1() { // from class: com.moneyfarm.sections.wizard.WizardManager$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Unit handleFlowsResponse$lambda$23;
                    handleFlowsResponse$lambda$23 = WizardManager.handleFlowsResponse$lambda$23(WizardFlowActivity.WizardFlowFragment.this, (UserEntity) obj2);
                    return handleFlowsResponse$lambda$23;
                }
            }, 1, null);
            return;
        }
        MfS.Companion companion = MfS.INSTANCE;
        Iterator<T> it = breadcrumb.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((WizardBreadcrumb) obj).getStatus() == WizardBreadcrumb.Status.TODO) {
                    break;
                }
            }
        }
        WizardBreadcrumb wizardBreadcrumb = (WizardBreadcrumb) obj;
        setFlowTitle(companion.smithers(wizardBreadcrumb != null ? wizardBreadcrumb.getTitle() : null, new MfSParam[0]));
        setBreadcrumbs(breadcrumb);
        String str = queryParams.get(WizardFlowActivity.PARAM_START_FROM_STEP);
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            str = null;
        }
        String str3 = str;
        if (str3 != null) {
            pair = new Pair(WizardEntryPoint.copy$default(start, null, str3, 1, null), MapsKt.minus(queryParams, WizardFlowActivity.PARAM_START_FROM_STEP));
        } else {
            pair = new Pair(start, queryParams);
        }
        loadStep(parent, wizard, (WizardEntryPoint) pair.component1(), breadcrumb, (Map) pair.component2(), MapsKt.emptyMap());
    }

    private final void loadStep(WizardFlowActivity.WizardFlowFragment parent, Wizard.Type wizard, WizardEntryPoint start, List<WizardBreadcrumb> breadcrumb, Map<String, String> queryParams, Map<String, String> additionalParams, Wizard.ParamsStrategy paramsStrategy, Map<String, ? extends Object> newParams) {
        Map<String, String> mutableMap = MapsKt.toMutableMap(additionalParams);
        if (paramsStrategy == Wizard.ParamsStrategy.Replace) {
            mutableMap.clear();
        }
        if (newParams != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(newParams.size()));
            Iterator<T> it = newParams.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), INSTANCE.explodeParams(String.valueOf(entry.getValue()), new WizardManager$loadStep$1$1$1$1(this)));
            }
            mutableMap.putAll(linkedHashMap);
        }
        Unit unit = Unit.INSTANCE;
        loadStep(parent, wizard, start, breadcrumb, queryParams, mutableMap);
    }

    private final void loadStep(final WizardFlowActivity.WizardFlowFragment parent, final Wizard.Type wizard, final WizardEntryPoint start, final List<WizardBreadcrumb> breadcrumb, final Map<String, String> queryParams, final Map<String, String> additionalParams) {
        parent.setLoading(true);
        parent.getParams().put(WizardFlowActivity.PARAM_ON_LOAD, new Function5() { // from class: com.moneyfarm.sections.wizard.WizardManager$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                Unit loadStep$lambda$30;
                loadStep$lambda$30 = WizardManager.loadStep$lambda$30(WizardManager.this, parent, wizard, start, breadcrumb, queryParams, additionalParams, (String) obj, (String) obj2, (Wizard.ParamsStrategy) obj3, (Map) obj4, (List) obj5);
                return loadStep$lambda$30;
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(queryParams);
        linkedHashMap.putAll(additionalParams);
        BuildersKt__Builders_commonKt.launch$default(this.lifecycleScope, null, null, new WizardManager$loadStep$3(this, parent, wizard, start, linkedHashMap, breadcrumb, queryParams, additionalParams, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadStep$lambda$30(WizardManager wizardManager, WizardFlowActivity.WizardFlowFragment wizardFlowFragment, Wizard.Type type, WizardEntryPoint wizardEntryPoint, List list, Map map, Map map2, String str, String str2, Wizard.ParamsStrategy paramsStrategy, Map map3, List list2) {
        wizardManager.trackStepEvents(list2);
        wizardManager.continueFlow(wizardFlowFragment, type, wizardEntryPoint, list, str, str2, map, map2, paramsStrategy, map3);
        return Unit.INSTANCE;
    }

    private final void continueFlow(WizardFlowActivity.WizardFlowFragment parent, Wizard.Type wizard, WizardEntryPoint start, List<WizardBreadcrumb> breadcrumb, String stepId, String url, Map<String, String> queryParams, Map<String, String> additionalParams, Wizard.ParamsStrategy paramsStrategy, Map<String, ? extends Object> newParams) {
        parent.setLoading(false);
        if (stepId == null) {
            if (handleUrl(parent, url)) {
                return;
            }
            loadFlows(parent, wizard, queryParams);
            return;
        }
        loadStep(parent, wizard, new WizardEntryPoint(start.getFlowId(), stepId), breadcrumb, queryParams, additionalParams, paramsStrategy, newParams);
    }

    public final void handleStepResponse(final WizardFlowActivity.WizardFlowFragment parent, final Wizard.Type wizard, final WizardEntryPoint start, final List<WizardBreadcrumb> breadcrumb, final WizardStep step, final Map<String, String> queryParams, final Map<String, String> additionalParams) {
        Pair pair;
        WizardFlowActivity.WizardFlowFragment parent2 = parent;
        Intrinsics.checkNotNullParameter(parent2, "parent");
        final Wizard.Type wizard2 = wizard;
        Intrinsics.checkNotNullParameter(wizard2, "wizard");
        final WizardEntryPoint start2 = start;
        Intrinsics.checkNotNullParameter(start2, "start");
        final List<WizardBreadcrumb> breadcrumb2 = breadcrumb;
        Intrinsics.checkNotNullParameter(breadcrumb2, "breadcrumb");
        final WizardStep step2 = step;
        Intrinsics.checkNotNullParameter(step2, "step");
        final Map<String, String> queryParams2 = queryParams;
        Intrinsics.checkNotNullParameter(queryParams2, "queryParams");
        final Map<String, String> additionalParams2 = additionalParams;
        Intrinsics.checkNotNullParameter(additionalParams2, "additionalParams");
        trackStepEvents(step2.getEvents());
        parent2.clearPages();
        this.mNotifiedWarnings.clear();
        this.mCallbackIndexNext = 0;
        this.mCallbackIndexPrev = 0;
        this.mGroups.clear();
        this.mGroups.addAll(VMGroup.INSTANCE.wrap(wizard2.getKey() + FileUtils.HIDDEN_PREFIX + step2.getId(), new VMComponent.WizardFlowInfo(wizard2.getKey(), start2.getFlowId(), step2.getId()), step2.getGroups(), this));
        String smithers = MfS.INSTANCE.smithers(step2.getTitle(), new MfSParam[0]);
        ArrayList arrayList = null;
        if (smithers.length() <= 0 || Intrinsics.areEqual(smithers, step2.getTitle())) {
            smithers = null;
        }
        setStepTitle(smithers);
        VMGroup vMGroup = (VMGroup) CollectionsKt.firstOrNull((List) this.mGroups);
        if (vMGroup == null) {
            Companion.notifyError$default(INSTANCE, parent2, null, 2, null);
            return;
        }
        List<WizardAction> actions = step2.getActions();
        if (actions != null) {
            ArrayList arrayList2 = new ArrayList();
            for (WizardAction wizardAction : actions) {
                WizardAction.Type type = wizardAction.getType();
                int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                if (i == 1 || i == 2) {
                    pair = TuplesKt.to(wizardAction, new Function1() { // from class: com.moneyfarm.sections.wizard.WizardManager$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit handleStepResponse$lambda$37$lambda$35;
                            handleStepResponse$lambda$37$lambda$35 = WizardManager.handleStepResponse$lambda$37$lambda$35(WizardManager.this, parent, wizard, start, breadcrumb, step, queryParams, additionalParams, (WizardAction) obj);
                            return handleStepResponse$lambda$37$lambda$35;
                        }
                    });
                } else if (i != 3) {
                    pair = null;
                } else {
                    final WizardFlowActivity.WizardFlowFragment wizardFlowFragment = parent2;
                    pair = TuplesKt.to(wizardAction, new Function1() { // from class: com.moneyfarm.sections.wizard.WizardManager$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit handleStepResponse$lambda$37$lambda$36;
                            handleStepResponse$lambda$37$lambda$36 = WizardManager.handleStepResponse$lambda$37$lambda$36(WizardManager.this, wizardFlowFragment, wizard2, start2, breadcrumb2, step2, queryParams2, additionalParams2, (WizardAction) obj);
                            return handleStepResponse$lambda$37$lambda$36;
                        }
                    });
                }
                if (pair != null) {
                    arrayList2.add(pair);
                }
                parent2 = parent;
                wizard2 = wizard;
                start2 = start;
                breadcrumb2 = breadcrumb;
                step2 = step;
                queryParams2 = queryParams;
                additionalParams2 = additionalParams;
            }
            arrayList = arrayList2;
        }
        setParams$default(this, arrayList, null, null, 6, null);
        if (step.getType() == WizardStep.Type.PortfolioPreview) {
            handleGroup(parent, wizard, start, breadcrumb, step, vMGroup, queryParams, false);
            parent.setPage(AbsPage.Page.PortfolioPreviewPage);
        } else {
            handleGroup$default(this, parent, wizard, start, breadcrumb, step, vMGroup, queryParams, false, 128, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleStepResponse$lambda$37$lambda$35(WizardManager wizardManager, WizardFlowActivity.WizardFlowFragment wizardFlowFragment, Wizard.Type type, WizardEntryPoint wizardEntryPoint, List list, WizardStep wizardStep, Map map, Map map2, WizardAction wizardAction) {
        wizardManager.nextStep(wizardFlowFragment, type, wizardEntryPoint, list, wizardStep, wizardAction, map, map2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleStepResponse$lambda$37$lambda$36(WizardManager wizardManager, WizardFlowActivity.WizardFlowFragment wizardFlowFragment, Wizard.Type type, WizardEntryPoint wizardEntryPoint, List list, WizardStep wizardStep, Map map, Map map2, WizardAction wizardAction) {
        wizardManager.prevStep(wizardFlowFragment, type, wizardEntryPoint, list, wizardStep, wizardAction, map, map2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setParams$default(WizardManager wizardManager, List list, VMGroup vMGroup, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            vMGroup = null;
        }
        if ((i & 4) != 0) {
            list2 = null;
        }
        wizardManager.setParams(list, vMGroup, list2);
    }

    private final void setParams(List<? extends Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>> actions, VMGroup group, List<WizardNotification> notifications) {
        this.mActions.clear();
        if (actions != null) {
            this.mActions.addAll(actions);
        }
        this.mGroup = group;
        this.mNotifications.clear();
        if (notifications != null) {
            this.mNotifications.addAll(VMNotification.INSTANCE.wrap(notifications, this));
        }
    }

    static /* synthetic */ void handleGroup$default(WizardManager wizardManager, WizardFlowActivity.WizardFlowFragment wizardFlowFragment, Wizard.Type type, WizardEntryPoint wizardEntryPoint, List list, WizardStep wizardStep, VMGroup vMGroup, Map map, boolean z, int i, Object obj) {
        wizardManager.handleGroup(wizardFlowFragment, type, wizardEntryPoint, list, wizardStep, vMGroup, map, (i & 128) != 0 ? true : z);
    }

    private final void handleGroup(final WizardFlowActivity.WizardFlowFragment parent, final Wizard.Type wizard, final WizardEntryPoint start, final List<WizardBreadcrumb> breadcrumb, final WizardStep step, final VMGroup group, final Map<String, String> queryParams, boolean setPage) {
        trackGroupEvents(group.getGroup().getEvents());
        this.mOnNextGroup = new Function0() { // from class: com.moneyfarm.sections.wizard.WizardManager$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit handleGroup$lambda$40;
                handleGroup$lambda$40 = WizardManager.handleGroup$lambda$40(WizardManager.this, parent, wizard, start, breadcrumb, step, group, queryParams);
                return handleGroup$lambda$40;
            }
        };
        this.mOnPrevGroup = new Function0() { // from class: com.moneyfarm.sections.wizard.WizardManager$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit handleGroup$lambda$41;
                handleGroup$lambda$41 = WizardManager.handleGroup$lambda$41(WizardManager.this, parent, wizard, start, breadcrumb, step, group, queryParams);
                return handleGroup$lambda$41;
            }
        };
        setParams(CollectionsKt.toList(this.mActions), group, step.getNotifications());
        Pair<Integer, Integer> progress = getProgress(group);
        if (progress != null) {
            parent.setProgress(getMStepTitle(), progress.getFirst().intValue(), progress.getSecond().intValue());
            parent.setProgressVisibility(true);
        } else {
            parent.setProgressVisibility(false);
        }
        if (setPage) {
            parent.setPage(AbsPage.Page.MultiComponentPage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleGroup$lambda$40(WizardManager wizardManager, WizardFlowActivity.WizardFlowFragment wizardFlowFragment, Wizard.Type type, WizardEntryPoint wizardEntryPoint, List list, WizardStep wizardStep, VMGroup vMGroup, Map map) {
        wizardManager.nextGroup(wizardFlowFragment, type, wizardEntryPoint, list, wizardStep, vMGroup, map);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleGroup$lambda$41(WizardManager wizardManager, WizardFlowActivity.WizardFlowFragment wizardFlowFragment, Wizard.Type type, WizardEntryPoint wizardEntryPoint, List list, WizardStep wizardStep, VMGroup vMGroup, Map map) {
        wizardManager.prevGroup(wizardFlowFragment, type, wizardEntryPoint, list, wizardStep, vMGroup, map);
        return Unit.INSTANCE;
    }

    private final void nextGroup(WizardFlowActivity.WizardFlowFragment parent, Wizard.Type wizard, WizardEntryPoint start, List<WizardBreadcrumb> breadcrumb, WizardStep step, VMGroup group, Map<String, String> queryParams) {
        Object obj;
        List<VMGroup> list = this.mGroups;
        Iterator<T> it = list.subList(list.indexOf(group) + 1, this.mGroups.size()).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (!((VMGroup) obj).isHidden()) {
                    break;
                }
            }
        }
        VMGroup vMGroup = (VMGroup) obj;
        if (vMGroup == null) {
            return;
        }
        handleGroup$default(this, parent, wizard, start, breadcrumb, step, vMGroup, queryParams, false, 128, null);
    }

    private final void prevGroup(WizardFlowActivity.WizardFlowFragment parent, Wizard.Type wizard, WizardEntryPoint start, List<WizardBreadcrumb> breadcrumb, WizardStep step, VMGroup group, Map<String, String> queryParams) {
        VMGroup vMGroup;
        List<VMGroup> list = this.mGroups;
        List<VMGroup> subList = list.subList(0, list.indexOf(group));
        ListIterator<VMGroup> listIterator = subList.listIterator(subList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                vMGroup = null;
                break;
            } else {
                vMGroup = listIterator.previous();
                if (!vMGroup.isHidden()) {
                    break;
                }
            }
        }
        VMGroup vMGroup2 = vMGroup;
        if (vMGroup2 == null) {
            return;
        }
        parent.removeLastPage();
        handleGroup(parent, wizard, start, breadcrumb, step, vMGroup2, queryParams, false);
    }

    private final void nextStep(WizardFlowActivity.WizardFlowFragment parent, Wizard.Type wizard, WizardEntryPoint start, List<WizardBreadcrumb> breadcrumb, WizardStep step, WizardAction action, Map<String, String> queryParams, Map<String, String> additionalParams) {
        if (action == null) {
            loadFlows(parent, wizard, queryParams);
        } else {
            handleAction(parent, wizard, start, breadcrumb, step, action, true, queryParams, additionalParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prevStep(WizardFlowActivity.WizardFlowFragment parent, Wizard.Type wizard, WizardEntryPoint start, List<WizardBreadcrumb> breadcrumb, WizardStep step, WizardAction action, Map<String, String> queryParams, Map<String, String> additionalParams) {
        if (action == null) {
            loadFlows(parent, wizard, queryParams);
        } else {
            handleAction(parent, wizard, start, breadcrumb, step, action, false, queryParams, additionalParams);
        }
    }

    private final boolean handleUrl(final WizardFlowActivity.WizardFlowFragment parent, String url) {
        if (url == null) {
            return false;
        }
        final String explodeParams = INSTANCE.explodeParams(url, new WizardManager$handleUrl$1$exploded$1(this));
        if (StringsKt.startsWith$default(explodeParams, "/modal", false, 2, (Object) null)) {
            FragmentActivity activity = parent.getActivity();
            if (activity != null) {
                AppRouter.handleUri$default(this.appRouter, activity, RouteUtils.INSTANCE.getUri(activity, explodeParams), false, false, 12, null);
            }
        } else {
            MfAbsFragment.updateMe$default(parent, null, new Function1() { // from class: com.moneyfarm.sections.wizard.WizardManager$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit handleUrl$lambda$51$lambda$50;
                    handleUrl$lambda$51$lambda$50 = WizardManager.handleUrl$lambda$51$lambda$50(explodeParams, this, parent, (UserEntity) obj);
                    return handleUrl$lambda$51$lambda$50;
                }
            }, 1, null);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit handleUrl$lambda$51$lambda$50(String str, WizardManager wizardManager, WizardFlowActivity.WizardFlowFragment wizardFlowFragment, UserEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppRoute.RouteToDashboard.VariantType variantType = null;
        Object[] objArr = 0;
        int i = 1;
        if (StringsKt.startsWith$default(str, "/dashboard", false, 2, (Object) null)) {
            AppRouter.navigateTo$default(wizardManager.appRouter, wizardFlowFragment.getActivity(), new AppRoute.RouteToDashboard(variantType, i, objArr == true ? 1 : 0), false, 4, null);
        } else if (StringsKt.startsWith$default(str, "/deeplink", false, 2, (Object) null)) {
            FragmentActivity activity = wizardFlowFragment.getActivity();
            if (activity != null) {
                AppRouter.handleUri$default(wizardManager.appRouter, activity, RouteUtils.INSTANCE.getUri(activity, str), false, false, 12, null);
            }
        } else {
            FragmentActivity activity2 = wizardFlowFragment.getActivity();
            if (activity2 != null) {
                CommonUtils.INSTANCE.startActivityURL(activity2, str, true);
            }
        }
        wizardFlowFragment.finishActivity();
        return Unit.INSTANCE;
    }

    private static final void handleAction$continueFlow(WizardManager wizardManager, WizardAction wizardAction, WizardFlowActivity.WizardFlowFragment wizardFlowFragment, Wizard.Type type, WizardEntryPoint wizardEntryPoint, List<WizardBreadcrumb> list, Map<String, String> map, Map<String, String> map2) {
        wizardManager.trackActionEvents(wizardAction.getEvents());
        wizardManager.continueFlow(wizardFlowFragment, type, wizardEntryPoint, list, wizardAction.getStep(), wizardAction.urlWithParams(), map, map2, wizardAction.getParamsStrategy(), wizardAction.getParams());
    }

    private final void handleAction(WizardFlowActivity.WizardFlowFragment parent, Wizard.Type wizard, WizardEntryPoint start, List<WizardBreadcrumb> breadcrumb, WizardStep step, WizardAction action, boolean isNext, Map<String, String> queryParams, Map<String, String> additionalParams) {
        List<WizardCallback> callbacks = action.getCallbacks();
        if (callbacks == null || callbacks.isEmpty()) {
            handleAction$continueFlow(this, action, parent, wizard, start, breadcrumb, queryParams, additionalParams);
        } else {
            parent.setLoading(true);
            handleAction$handleCallback(this, callbacks, action, parent, wizard, start, breadcrumb, queryParams, additionalParams, step, null, isNext);
        }
    }

    private static final Pair<Integer, WizardCallback> handleAction$handleCallback$nextCallback(List<WizardCallback> list, final WizardCallback wizardCallback) {
        WizardCallback wizardCallback2 = (WizardCallback) (wizardCallback == null ? CollectionsKt.firstOrNull((List) list) : isNotAttached.next(list, new Function1() { // from class: com.moneyfarm.sections.wizard.WizardManager$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean handleAction$handleCallback$nextCallback$lambda$52;
                handleAction$handleCallback$nextCallback$lambda$52 = WizardManager.handleAction$handleCallback$nextCallback$lambda$52(WizardCallback.this, (WizardCallback) obj);
                return Boolean.valueOf(handleAction$handleCallback$nextCallback$lambda$52);
            }
        }));
        int indexOf = list.indexOf(wizardCallback2);
        if (wizardCallback2 == null) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(indexOf), wizardCallback2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean handleAction$handleCallback$nextCallback$lambda$52(WizardCallback wizardCallback, WizardCallback wizardCallback2) {
        return Intrinsics.areEqual(wizardCallback2, wizardCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleAction$handleCallback$invokeCallback$saveState(boolean z, WizardManager wizardManager, int i) {
        if (z) {
            wizardManager.mCallbackIndexNext = i;
        } else {
            wizardManager.mCallbackIndexPrev = i;
        }
    }

    private static final String handleAction$handleCallback$invokeCallback$storeCallbackResponseItem$getKey(String str) {
        return StringSubstitutor.DEFAULT_VAR_START + str + StringSubstitutor.DEFAULT_VAR_END;
    }

    private static final void handleAction$handleCallback$invokeCallback$storeCallbackResponseItem(WizardManager wizardManager, Object obj, String str) {
        if (obj == null) {
            return;
        }
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            for (String str2 : map.keySet()) {
                handleAction$handleCallback$invokeCallback$storeCallbackResponseItem(wizardManager, map.get(str2), str + FileUtils.HIDDEN_PREFIX + str2);
            }
        }
        wizardManager.setValue(handleAction$handleCallback$invokeCallback$storeCallbackResponseItem$getKey(str), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleAction$handleCallback$invokeCallback$handleCallbackResponse(WizardManager wizardManager, String str, String str2) {
        Object m22924constructorimpl;
        Object m22924constructorimpl2;
        Object m22924constructorimpl3;
        Object m22924constructorimpl4;
        Object m22924constructorimpl5;
        Object m22924constructorimpl6;
        try {
            try {
                SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
                Type type = new TypeToken<Map<String, ? extends Object>>() { // from class: com.moneyfarm.sections.wizard.WizardManager$handleAction$handleCallback$invokeCallback$handleCallbackResponse$$inlined$deserializeWithFallback$1
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Json kotlinxJson = serializationUtils.getKotlinxJson();
                    kotlinxJson.getSerializersModule();
                    m22924constructorimpl6 = Result.m22924constructorimpl(kotlinxJson.decodeFromString(new LinkedHashMapSerializer(StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(new ContextualSerializer(Reflection.getOrCreateKotlinClass(Object.class)))), str));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m22924constructorimpl6 = Result.m22924constructorimpl(ResultKt.createFailure(th));
                }
                Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl6);
                if (m22927exceptionOrNullimpl != null) {
                    Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(str, type);
                    SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
                    SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
                    String simpleName = Reflection.getOrCreateKotlinClass(Map.class).getSimpleName();
                    SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName == null ? "Unknown" : simpleName, m22927exceptionOrNullimpl, null, fromJson, null, 40, null);
                    m22924constructorimpl6 = fromJson;
                }
                handleAction$handleCallback$invokeCallback$storeCallbackResponseItem(wizardManager, (Map) m22924constructorimpl6, str2);
            } catch (Exception unused) {
                SerializationUtils serializationUtils2 = SerializationUtils.INSTANCE;
                Type type2 = new TypeToken<Boolean>() { // from class: com.moneyfarm.sections.wizard.WizardManager$handleAction$handleCallback$invokeCallback$handleCallbackResponse$$inlined$deserializeWithFallback$3
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                try {
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        Json kotlinxJson2 = serializationUtils2.getKotlinxJson();
                        kotlinxJson2.getSerializersModule();
                        m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson2.decodeFromString(BooleanSerializer.INSTANCE, str));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th2));
                    }
                    Throwable m22927exceptionOrNullimpl2 = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
                    if (m22927exceptionOrNullimpl2 != null) {
                        Object fromJson2 = SerializationUtils.INSTANCE.getGson().fromJson(str, type2);
                        SerializationLoggingUtils serializationLoggingUtils2 = SerializationLoggingUtils.INSTANCE;
                        SerializationLoggingUtils.Operation operation2 = SerializationLoggingUtils.Operation.Deserialization;
                        String simpleName2 = Reflection.getOrCreateKotlinClass(Boolean.class).getSimpleName();
                        SerializationLoggingUtils.log$default(serializationLoggingUtils2, operation2, simpleName2 == null ? "Unknown" : simpleName2, m22927exceptionOrNullimpl2, null, fromJson2, null, 40, null);
                        m22924constructorimpl = fromJson2;
                    }
                    Boolean bool = (Boolean) m22924constructorimpl;
                    bool.booleanValue();
                    handleAction$handleCallback$invokeCallback$storeCallbackResponseItem(wizardManager, bool, str2);
                } catch (Exception unused2) {
                    SerializationUtils serializationUtils3 = SerializationUtils.INSTANCE;
                    Type type3 = new TypeToken<Double>() { // from class: com.moneyfarm.sections.wizard.WizardManager$handleAction$handleCallback$invokeCallback$handleCallbackResponse$$inlined$deserializeWithFallback$5
                    }.getType();
                    Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
                    try {
                        try {
                            Result.Companion companion5 = Result.INSTANCE;
                            Json kotlinxJson3 = serializationUtils3.getKotlinxJson();
                            kotlinxJson3.getSerializersModule();
                            m22924constructorimpl3 = Result.m22924constructorimpl(kotlinxJson3.decodeFromString(DoubleSerializer.INSTANCE, str));
                        } catch (Exception unused3) {
                            return;
                        }
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.INSTANCE;
                        m22924constructorimpl3 = Result.m22924constructorimpl(ResultKt.createFailure(th3));
                    }
                    Throwable m22927exceptionOrNullimpl3 = Result.m22927exceptionOrNullimpl(m22924constructorimpl3);
                    if (m22927exceptionOrNullimpl3 != null) {
                        Object fromJson3 = SerializationUtils.INSTANCE.getGson().fromJson(str, type3);
                        SerializationLoggingUtils serializationLoggingUtils3 = SerializationLoggingUtils.INSTANCE;
                        SerializationLoggingUtils.Operation operation3 = SerializationLoggingUtils.Operation.Deserialization;
                        String simpleName3 = Reflection.getOrCreateKotlinClass(Double.class).getSimpleName();
                        SerializationLoggingUtils.log$default(serializationLoggingUtils3, operation3, simpleName3 == null ? "Unknown" : simpleName3, m22927exceptionOrNullimpl3, null, fromJson3, null, 40, null);
                        m22924constructorimpl3 = fromJson3;
                    }
                    handleAction$handleCallback$invokeCallback$storeCallbackResponseItem(wizardManager, Double.valueOf(((Number) m22924constructorimpl3).doubleValue()), str2);
                }
            }
        } catch (Exception unused4) {
            SerializationUtils serializationUtils4 = SerializationUtils.INSTANCE;
            Type type4 = new TypeToken<List<? extends Object>>() { // from class: com.moneyfarm.sections.wizard.WizardManager$handleAction$handleCallback$invokeCallback$handleCallbackResponse$$inlined$deserializeWithFallback$2
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type4, "getType(...)");
            try {
                try {
                    Result.Companion companion7 = Result.INSTANCE;
                    Json kotlinxJson4 = serializationUtils4.getKotlinxJson();
                    m22924constructorimpl5 = Result.m22924constructorimpl(kotlinxJson4.decodeFromString(new ArrayListSerializer(BuiltinSerializersKt.getNullable(SerializersKt.noCompiledSerializer(kotlinxJson4.getSerializersModule(), Reflection.getOrCreateKotlinClass(Object.class)))), str));
                } catch (Throwable th4) {
                    Result.Companion companion8 = Result.INSTANCE;
                    m22924constructorimpl5 = Result.m22924constructorimpl(ResultKt.createFailure(th4));
                }
                Throwable m22927exceptionOrNullimpl4 = Result.m22927exceptionOrNullimpl(m22924constructorimpl5);
                if (m22927exceptionOrNullimpl4 != null) {
                    Object fromJson4 = SerializationUtils.INSTANCE.getGson().fromJson(str, type4);
                    SerializationLoggingUtils serializationLoggingUtils4 = SerializationLoggingUtils.INSTANCE;
                    SerializationLoggingUtils.Operation operation4 = SerializationLoggingUtils.Operation.Deserialization;
                    String simpleName4 = Reflection.getOrCreateKotlinClass(List.class).getSimpleName();
                    SerializationLoggingUtils.log$default(serializationLoggingUtils4, operation4, simpleName4 == null ? "Unknown" : simpleName4, m22927exceptionOrNullimpl4, null, fromJson4, null, 40, null);
                    m22924constructorimpl5 = fromJson4;
                }
                handleAction$handleCallback$invokeCallback$storeCallbackResponseItem(wizardManager, (List) m22924constructorimpl5, str2);
            } catch (Exception unused5) {
                SerializationUtils serializationUtils5 = SerializationUtils.INSTANCE;
                Type type5 = new TypeToken<Integer>() { // from class: com.moneyfarm.sections.wizard.WizardManager$handleAction$handleCallback$invokeCallback$handleCallbackResponse$$inlined$deserializeWithFallback$4
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type5, "getType(...)");
                try {
                    try {
                        Result.Companion companion9 = Result.INSTANCE;
                        Json kotlinxJson5 = serializationUtils5.getKotlinxJson();
                        kotlinxJson5.getSerializersModule();
                        m22924constructorimpl4 = Result.m22924constructorimpl(kotlinxJson5.decodeFromString(IntSerializer.INSTANCE, str));
                    } catch (Exception unused6) {
                        SerializationUtils serializationUtils6 = SerializationUtils.INSTANCE;
                        Type type6 = new TypeToken<String>() { // from class: com.moneyfarm.sections.wizard.WizardManager$handleAction$handleCallback$invokeCallback$handleCallbackResponse$$inlined$deserializeWithFallback$6
                        }.getType();
                        Intrinsics.checkNotNullExpressionValue(type6, "getType(...)");
                        try {
                            Result.Companion companion10 = Result.INSTANCE;
                            Json kotlinxJson6 = serializationUtils6.getKotlinxJson();
                            kotlinxJson6.getSerializersModule();
                            m22924constructorimpl2 = Result.m22924constructorimpl(kotlinxJson6.decodeFromString(StringSerializer.INSTANCE, str));
                        } catch (Throwable th5) {
                            Result.Companion companion11 = Result.INSTANCE;
                            m22924constructorimpl2 = Result.m22924constructorimpl(ResultKt.createFailure(th5));
                        }
                        Throwable m22927exceptionOrNullimpl5 = Result.m22927exceptionOrNullimpl(m22924constructorimpl2);
                        if (m22927exceptionOrNullimpl5 != null) {
                            Object fromJson5 = SerializationUtils.INSTANCE.getGson().fromJson(str, type6);
                            SerializationLoggingUtils serializationLoggingUtils5 = SerializationLoggingUtils.INSTANCE;
                            SerializationLoggingUtils.Operation operation5 = SerializationLoggingUtils.Operation.Deserialization;
                            String simpleName5 = Reflection.getOrCreateKotlinClass(String.class).getSimpleName();
                            SerializationLoggingUtils.log$default(serializationLoggingUtils5, operation5, simpleName5 == null ? "Unknown" : simpleName5, m22927exceptionOrNullimpl5, null, fromJson5, null, 40, null);
                            m22924constructorimpl2 = fromJson5;
                        }
                        handleAction$handleCallback$invokeCallback$storeCallbackResponseItem(wizardManager, (String) m22924constructorimpl2, str2);
                        return;
                    }
                } catch (Throwable th6) {
                    Result.Companion companion12 = Result.INSTANCE;
                    m22924constructorimpl4 = Result.m22924constructorimpl(ResultKt.createFailure(th6));
                }
                Throwable m22927exceptionOrNullimpl6 = Result.m22927exceptionOrNullimpl(m22924constructorimpl4);
                if (m22927exceptionOrNullimpl6 != null) {
                    Object fromJson6 = SerializationUtils.INSTANCE.getGson().fromJson(str, type5);
                    SerializationLoggingUtils serializationLoggingUtils6 = SerializationLoggingUtils.INSTANCE;
                    SerializationLoggingUtils.Operation operation6 = SerializationLoggingUtils.Operation.Deserialization;
                    String simpleName6 = Reflection.getOrCreateKotlinClass(Integer.class).getSimpleName();
                    SerializationLoggingUtils.log$default(serializationLoggingUtils6, operation6, simpleName6 == null ? "Unknown" : simpleName6, m22927exceptionOrNullimpl6, null, fromJson6, null, 40, null);
                    m22924constructorimpl4 = fromJson6;
                }
                handleAction$handleCallback$invokeCallback$storeCallbackResponseItem(wizardManager, Integer.valueOf(((Number) m22924constructorimpl4).intValue()), str2);
            }
        }
    }

    private static final void handleAction$handleCallback$invokeCallback(WizardManager wizardManager, WizardFlowActivity.WizardFlowFragment wizardFlowFragment, Wizard.Type type, WizardStep wizardStep, List<WizardCallback> list, WizardAction wizardAction, WizardEntryPoint wizardEntryPoint, List<WizardBreadcrumb> list2, Map<String, String> map, Map<String, String> map2, WizardCallback wizardCallback, int i, boolean z) {
        String method = wizardCallback.getMethod();
        String url = wizardCallback.getUrl();
        String explodeParams = url != null ? INSTANCE.explodeParams(url, new WizardManager$handleAction$handleCallback$invokeCallback$callbackUrl$1$1(wizardManager)) : null;
        Object payload = wizardCallback.getPayload(new WizardManager$handleAction$handleCallback$invokeCallback$callbackPayload$1(wizardManager));
        WizardManager$handleAction$handleCallback$invokeCallback$mfCallback$1 wizardManager$handleAction$handleCallback$invokeCallback$mfCallback$1 = new WizardManager$handleAction$handleCallback$invokeCallback$mfCallback$1(wizardCallback, wizardManager, wizardFlowFragment, z, type, wizardStep, i, list, wizardAction, wizardEntryPoint, list2, map, map2);
        if (method != null) {
            switch (method.hashCode()) {
                case 79599:
                    String str = explodeParams;
                    if (method.equals("PUT")) {
                        Datamanager.genericPUT$default(wizardManager.datamanager, null, null, str, payload, wizardManager$handleAction$handleCallback$invokeCallback$mfCallback$1, 2, null);
                        return;
                    }
                    break;
                case 2461856:
                    String str2 = explodeParams;
                    if (method.equals("POST")) {
                        Datamanager.genericPOST$default(wizardManager.datamanager, (Activity) null, (Map) null, str2, payload, wizardManager$handleAction$handleCallback$invokeCallback$mfCallback$1, 2, (Object) null);
                        return;
                    }
                    break;
                case 75900968:
                    String str3 = explodeParams;
                    if (method.equals("PATCH")) {
                        Datamanager.genericPATCH$default(wizardManager.datamanager, null, null, str3, payload, wizardManager$handleAction$handleCallback$invokeCallback$mfCallback$1, 2, null);
                        return;
                    }
                    break;
                case 2012838315:
                    if (method.equals(FirebasePerformance.HttpMethod.DELETE)) {
                        Datamanager.genericDELETE$default(wizardManager.datamanager, null, null, explodeParams, wizardManager$handleAction$handleCallback$invokeCallback$mfCallback$1, 2, null);
                        return;
                    }
                    break;
            }
        }
        Companion.notifyError$default(INSTANCE, wizardFlowFragment, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleAction$handleCallback(WizardManager wizardManager, List<WizardCallback> list, WizardAction wizardAction, WizardFlowActivity.WizardFlowFragment wizardFlowFragment, Wizard.Type type, WizardEntryPoint wizardEntryPoint, List<WizardBreadcrumb> list2, Map<String, String> map, Map<String, String> map2, WizardStep wizardStep, WizardCallback wizardCallback, boolean z) {
        Pair<Integer, WizardCallback> handleAction$handleCallback$nextCallback = handleAction$handleCallback$nextCallback(list, wizardCallback);
        if (handleAction$handleCallback$nextCallback == null) {
            handleAction$continueFlow(wizardManager, wizardAction, wizardFlowFragment, type, wizardEntryPoint, list2, map, map2);
        } else {
            handleAction$handleCallback$invokeCallback(wizardManager, wizardFlowFragment, type, wizardStep, list, wizardAction, wizardEntryPoint, list2, map, map2, handleAction$handleCallback$nextCallback.getSecond(), handleAction$handleCallback$nextCallback.getFirst().intValue(), z);
        }
    }

    public final List<WizardActionsWrapper> sortActions(List<? extends Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>> actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        List reversed = CollectionsKt.reversed(CollectionsKt.sortedWith(actions, new Comparator() { // from class: com.moneyfarm.sections.wizard.WizardManager$sortActions$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                WizardAction.Type type = ((WizardAction) ((Pair) t).getFirst()).getType();
                Integer valueOf = type != null ? Integer.valueOf(type.getWeight()) : null;
                WizardAction.Type type2 = ((WizardAction) ((Pair) t2).getFirst()).getType();
                return ComparisonsKt.compareValues(valueOf, type2 != null ? Integer.valueOf(type2.getWeight()) : null);
            }
        }));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(reversed, 10));
        Iterator it = reversed.iterator();
        while (it.hasNext()) {
            arrayList.add(new WizardActionsWrapper(CollectionsKt.listOf((Pair) it.next())));
        }
        return arrayList;
    }

    /* compiled from: WizardManager.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B-\u0012$\u0010\u0002\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u00060\u00040\u0003¢\u0006\u0004\b\b\u0010\tR/\u0010\u0002\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u00060\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/wizard/WizardManager$WizardActionsWrapper;", "", "actions", "", "Lkotlin/Pair;", "Lcom/moneyfarm/data/legacy/WizardAction;", "Lkotlin/Function1;", "", "<init>", "(Ljava/util/List;)V", "getActions", "()Ljava/util/List;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class WizardActionsWrapper {
        public static final int $stable = 8;
        private final List<Pair<WizardAction, Function1<WizardAction, Unit>>> actions;

        /* JADX WARN: Multi-variable type inference failed */
        public WizardActionsWrapper(List<? extends Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>> actions) {
            Intrinsics.checkNotNullParameter(actions, "actions");
            this.actions = actions;
        }

        public final List<Pair<WizardAction, Function1<WizardAction, Unit>>> getActions() {
            return this.actions;
        }
    }
}
