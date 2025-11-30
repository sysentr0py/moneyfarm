package com.moneyfarm.core;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.EitherKt;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.reflect.TypeToken;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.implementations.SplitIOFacility;
import com.moneyfarm.core.utils.GenericBannerKey;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.SerializationLoggingUtils;
import com.moneyfarm.data.SerializationUtils;
import com.moneyfarm.data.legacy.Address;
import com.moneyfarm.data.legacy.AssetAllocation;
import com.moneyfarm.data.legacy.CityLookup;
import com.moneyfarm.data.legacy.Config;
import com.moneyfarm.data.legacy.Country;
import com.moneyfarm.data.legacy.Document;
import com.moneyfarm.data.legacy.InAppCuratedContent;
import com.moneyfarm.data.legacy.Nationality;
import com.moneyfarm.data.legacy.PipApplication;
import com.moneyfarm.data.legacy.PipContract;
import com.moneyfarm.data.legacy.PortfolioIdToGoalId;
import com.moneyfarm.data.legacy.StaticFeesData;
import com.moneyfarm.data.legacy.TaxCountry;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardStep;
import com.moneyfarm.data.mappers.fees.StaticFeesMapper;
import com.moneyfarm.data.mappers.user.PlatformMapper;
import com.moneyfarm.data.network.client.MfClient;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.client.RefreshTokenRepository;
import com.moneyfarm.data.network.model.Auth0Associate;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.data.network.model.Auth0Challenge;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.data.preferences.EnrollmentManager;
import com.moneyfarm.data.preferences.PinManager;
import com.moneyfarm.data.preferences.PlatformManager;
import com.moneyfarm.data.publicApi.Activities;
import com.moneyfarm.data.publicApi.AppPreferences;
import com.moneyfarm.data.publicApi.AuthEnrollment;
import com.moneyfarm.data.publicApi.ModelPortfolioBreakdownEntity;
import com.moneyfarm.data.publicApi.PayeeDetails;
import com.moneyfarm.data.publicApi.PaymentReferenceRequest;
import com.moneyfarm.data.publicApi.PaymentReferenceResponse;
import com.moneyfarm.data.publicApi.VideoCallParams;
import com.moneyfarm.data.publicApi.payment.ConfirmPaymentOrderRequest;
import com.moneyfarm.data.publicApi.payment.PaymentOrder;
import com.moneyfarm.data.publicApi.user.User;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.fees.StaticFeesEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.security.PassCodeActivity;
import com.moneyfarm.sections.login.LoginActivity;
import com.moneyfarm.sections.pension.add.AddPensionActivity;
import com.moneyfarm.tools.DevelopmentToolsKt;
import com.rudderstack.android.sdk.core.MessageType;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import defpackage.getReadableAddress;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.Geo;
import io.sentry.protocol.Message;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import okhttp3.ResponseBody;

/* compiled from: Datamanager.kt */
@Metadata(d1 = {"\u0000¶\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ó\u00012\u00020\u0001:\u0002ó\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015JB\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020\u001e2\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010,2\u0010\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010.J\u0006\u0010/\u001a\u00020'J\u0012\u00100\u001a\u00020'2\b\u00101\u001a\u0004\u0018\u00010\u001eH\u0002J\u0006\u00102\u001a\u000203J\u0006\u00104\u001a\u000205J\u000e\u00106\u001a\u00020'2\u0006\u00107\u001a\u000203J\u001e\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'092\u0006\u0010:\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010;J\u001a\u0010<\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010=\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\"0!J\b\u0010>\u001a\u0004\u0018\u00010\u001eJ\b\u0010?\u001a\u0004\u0018\u00010\u001eJ\r\u0010@\u001a\u0004\u0018\u00010A¢\u0006\u0002\u0010BJ\u0006\u0010C\u001a\u00020'J\u0018\u0010D\u001a\u00020'2\u0010\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010E\u0018\u00010.J@\u0010F\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010G\u001a\u00020\u001e2\u0006\u0010H\u001a\u00020\u001e2\u001e\u0010-\u001a\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u001d\u0018\u00010.J\u0018\u0010I\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010J\u0018\u00010\"H\u0086@¢\u0006\u0002\u0010KJ,\u0010L\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010M\u001a\u0004\u0018\u00010\u001e2\u0010\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010N\u0018\u00010.J*\u0010O\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010P\u001a\u00020\u001e2\u0010\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010N\u0018\u00010.J*\u0010Q\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010R\u001a\u00020\u001e2\u0010\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010N\u0018\u00010.J*\u0010S\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010T\u001a\u00020\u001e2\u0010\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010N\u0018\u00010.J\u001c\u0010U\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020V\u0018\u00010\"09H\u0086@¢\u0006\u0002\u0010KJ,\u0010W\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020X\u0018\u00010\"092\u0006\u0010:\u001a\u00020\u001e2\u0006\u0010Y\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010ZJ,\u0010[\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020X\u0018\u00010\"092\u0006\u0010:\u001a\u00020\u001e2\u0006\u0010Y\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010ZJX\u0010\\\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020X\u0018\u00010\"092\u0006\u0010:\u001a\u00020\u001e2\u0006\u0010Y\u001a\u00020\u001e2\u0006\u0010]\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e2\u0006\u0010^\u001a\u00020\u001e2\u0006\u0010_\u001a\u00020`2\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\u001eH\u0086@¢\u0006\u0002\u0010bJ\u0016\u0010c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'09H\u0086@¢\u0006\u0002\u0010KJ\u001c\u0010d\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020X\u0018\u00010\"09H\u0082@¢\u0006\u0002\u0010KJ\u001c\u0010e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020X\u0018\u00010\"09H\u0086@¢\u0006\u0002\u0010KJ\u0006\u0010f\u001a\u00020'J\u0006\u0010g\u001a\u00020'J(\u0010h\u001a\u00020'2\u0006\u0010i\u001a\u00020`2\u0006\u0010j\u001a\u00020`2\u0006\u0010k\u001a\u00020`2\u0006\u0010l\u001a\u00020`H\u0002J \u0010m\u001a\u00020'2\u0006\u0010j\u001a\u00020`2\u0006\u0010n\u001a\u00020`2\u0006\u0010l\u001a\u00020`H\u0002J\u0014\u0010o\u001a\b\u0012\u0004\u0012\u00020p09H\u0086@¢\u0006\u0002\u0010KJ>\u0010q\u001a\b\u0012\u0004\u0012\u00020r092\u0006\u0010s\u001a\u00020t2\u0006\u0010u\u001a\u00020t2\b\u0010v\u001a\u0004\u0018\u00010\u001e2\u000e\b\u0002\u0010w\u001a\b\u0012\u0004\u0012\u00020y0xH\u0086@¢\u0006\u0002\u0010zJ\u0014\u0010{\u001a\b\u0012\u0004\u0012\u00020|09H\u0086@¢\u0006\u0002\u0010KJ*\u0010}\u001a\b\u0012\u0004\u0012\u00020|092\u0014\u0010~\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0086@¢\u0006\u0002\u0010\u007fJ9\u0010\u0080\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020X\u0018\u00010\"092\u0007\u0010\u0081\u0001\u001a\u00020\u001e2\u0007\u0010\u0082\u0001\u001a\u00020\u001e2\u0007\u0010\u0083\u0001\u001a\u00020`H\u0086@¢\u0006\u0003\u0010\u0084\u0001JV\u0010\u0085\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e092\u0007\u0010\u0081\u0001\u001a\u00020\u001e2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u001e2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u001e2\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u001e2\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u001e2\u0007\u0010\u0083\u0001\u001a\u00020`H\u0086@¢\u0006\u0003\u0010\u008a\u0001J2\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u0001092\u0007\u0010\u0081\u0001\u001a\u00020\u001e2\u0007\u0010\u008d\u0001\u001a\u00020\u001e2\u0007\u0010\u008e\u0001\u001a\u00020\u001eH\u0086@¢\u0006\u0003\u0010\u008f\u0001J@\u0010\u0090\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'092\u0006\u0010:\u001a\u00020\u001e2\u0006\u0010Y\u001a\u00020\u001e2\u000b\b\u0002\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u001e2\t\b\u0002\u0010\u0092\u0001\u001a\u00020`H\u0086@¢\u0006\u0003\u0010\u0093\u0001J9\u0010\u0094\u0001\u001a\u001b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0!\u0012\u0005\u0012\u00030\u0095\u00010!2\u0006\u0010:\u001a\u00020\u001e2\u0007\u0010\u0096\u0001\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010ZJC\u0010\u0097\u0001\u001a\u001b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0!\u0012\u0005\u0012\u00030\u0095\u00010!2\u0006\u0010:\u001a\u00020\u001e2\u0007\u0010\u0096\u0001\u001a\u00020\u001e2\u0007\u0010\u0098\u0001\u001a\u00020\u001eH\u0086@¢\u0006\u0003\u0010\u008f\u0001J)\u0010\u0099\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'092\b\u0010:\u001a\u0004\u0018\u00010\u001e2\u0006\u0010Y\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010ZJ\u000f\u0010\u009a\u0001\u001a\u00020'2\u0006\u00107\u001a\u000205J\u0010\u0010\u009b\u0001\u001a\u00030\u009c\u0001H\u0086@¢\u0006\u0002\u0010KJ\u0013\u0010\u009d\u0001\u001a\u00020'2\b\u0010:\u001a\u0004\u0018\u00010\u001eH\u0002J\u001c\u0010\u009e\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u009f\u00010\"09H\u0086@¢\u0006\u0002\u0010KJ4\u0010 \u0001\u001a\u001e\u0012\u0005\u0012\u00030¢\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001d0¡\u00012\u0007\u0010£\u0001\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010;J'\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020'092\u0007\u0010¥\u0001\u001a\u00020\u001e2\u0007\u0010¦\u0001\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010ZJ\u001e\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020'092\u0007\u0010¦\u0001\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010;J\u001c\u0010¨\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030©\u00010\"09H\u0086@¢\u0006\u0002\u0010KJ1\u0010ª\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030«\u00010\"092\u0012\b\u0002\u0010¬\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00ad\u0001H\u0086@¢\u0006\u0003\u0010®\u0001J\u001f\u0010¯\u0001\u001a\t\u0012\u0005\u0012\u00030«\u0001092\u0007\u0010°\u0001\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010;J)\u0010±\u0001\u001a\t\u0012\u0005\u0012\u00030«\u0001092\u0007\u0010°\u0001\u001a\u00020\u001e2\u0007\u0010+\u001a\u00030²\u0001H\u0086@¢\u0006\u0003\u0010³\u0001J#\u0010´\u0001\u001a\t\u0012\u0005\u0012\u00030µ\u0001092\u000b\b\u0002\u0010¶\u0001\u001a\u0004\u0018\u00010\u001eH\u0086@¢\u0006\u0002\u0010;J \u0010·\u0001\u001a\t\u0012\u0005\u0012\u00030¸\u0001092\u0007\u0010+\u001a\u00030¹\u0001H\u0086@¢\u0006\u0003\u0010º\u0001J\u0018\u0010»\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010¼\u000109H\u0086@¢\u0006\u0002\u0010KJ\u0018\u0010½\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010¾\u000109H\u0086@¢\u0006\u0002\u0010KJ\"\u0010¿\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010À\u0001092\b\u0010M\u001a\u0004\u0018\u00010\u001eH\u0086@¢\u0006\u0002\u0010;J/\u0010Á\u0001\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\t\u0010Â\u0001\u001a\u0004\u0018\u00010\u001e2\u0011\u0010-\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010Ã\u0001\u0018\u00010.J7\u0010Ä\u0001\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\t\u0010Å\u0001\u001a\u0004\u0018\u00010\u001e2\u0019\u0010-\u001a\u0015\u0012\u000f\u0012\r\u0012\u0007\u0012\u0005\u0018\u00010Æ\u0001\u0018\u00010\"\u0018\u00010.J&\u0010Ç\u0001\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0011\u0010-\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010È\u0001\u0018\u00010.H\u0002J-\u0010É\u0001\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0018\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d0.H\u0002J3\u0010Ê\u0001\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2 \u0010-\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\"0!0.J\t\u0010Ë\u0001\u001a\u00020'H\u0002J&\u0010Ì\u0001\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0011\u0010-\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010Í\u0001\u0018\u00010.H\u0002J-\u0010Î\u0001\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0018\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020$0\u001d0.H\u0002J3\u0010Ï\u0001\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2 \u0010-\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00010$\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\"0!0.J\t\u0010Ð\u0001\u001a\u00020'H\u0002J\u0007\u0010Ñ\u0001\u001a\u00020`J\u0007\u0010Ò\u0001\u001a\u00020'J\u0007\u0010Ó\u0001\u001a\u00020tJ\u0007\u0010Ô\u0001\u001a\u00020'J\u0007\u0010Õ\u0001\u001a\u00020`J\u0011\u0010Ö\u0001\u001a\u00020`2\b\u0010×\u0001\u001a\u00030Ø\u0001J\u0011\u0010Ù\u0001\u001a\u00020'2\b\u0010×\u0001\u001a\u00030Ø\u0001J)\u0010Ú\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d2\u0012\u0010~\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002J@\u0010Û\u0001\u001a\t\u0012\u0005\u0012\u00030Ü\u0001092\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010Ý\u0001\u001a\u00030Þ\u00012\u0013\u0010ß\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001dH\u0086@¢\u0006\u0003\u0010à\u0001JT\u0010á\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010â\u0001092\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010Ý\u0001\u001a\u00030Þ\u00012\u0007\u0010ã\u0001\u001a\u00020\u001e2\u0007\u0010ä\u0001\u001a\u00020\u001e2\u0013\u0010ß\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001dH\u0086@¢\u0006\u0003\u0010å\u0001J&\u0010æ\u0001\u001a\u0011\u0012\u0005\u0012\u00030ç\u0001\u0012\u0005\u0012\u00030è\u00010¡\u00012\u0006\u0010M\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010;J&\u0010é\u0001\u001a\u0011\u0012\u0005\u0012\u00030ç\u0001\u0012\u0005\u0012\u00030ê\u00010¡\u00012\u0006\u0010M\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010;J=\u0010ë\u0001\u001a\u0004\u0018\u00010N2\b\u0010(\u001a\u0004\u0018\u00010)2\u0015\b\u0002\u0010ì\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010M\u001a\u0004\u0018\u00010\u001eH\u0086@¢\u0006\u0003\u0010í\u0001JG\u0010î\u0001\u001a\u0004\u0018\u00010N2\b\u0010(\u001a\u0004\u0018\u00010)2\u0015\b\u0002\u0010ì\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010M\u001a\u0004\u0018\u00010\u001e2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u0086@¢\u0006\u0003\u0010ï\u0001JD\u0010ë\u0001\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0015\b\u0002\u0010ì\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010M\u001a\u0004\u0018\u00010\u001e2\u0010\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010N\u0018\u00010.JD\u0010ð\u0001\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0015\b\u0002\u0010ì\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010M\u001a\u0004\u0018\u00010\u001e2\u0010\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010N\u0018\u00010.JN\u0010î\u0001\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0015\b\u0002\u0010ì\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010M\u001a\u0004\u0018\u00010\u001e2\b\u0010+\u001a\u0004\u0018\u00010\u00012\u0010\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010N\u0018\u00010.JN\u0010ñ\u0001\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0015\b\u0002\u0010ì\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010M\u001a\u0004\u0018\u00010\u001e2\b\u0010+\u001a\u0004\u0018\u00010\u00012\u0010\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010N\u0018\u00010.JN\u0010ò\u0001\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0015\b\u0002\u0010ì\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010M\u001a\u0004\u0018\u00010\u001e2\b\u0010+\u001a\u0004\u0018\u00010\u00012\u0010\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010N\u0018\u00010.R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\b\u0016R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\b\u0017R\u0010\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\b\u0018R\u0015\u0010\u0010\u001a\u00020\u00118G¢\u0006\n\n\u0002\b\u001b\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010 \u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\"\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020$\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010%\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010$\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\"\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006ô\u0001"}, d2 = {"Lcom/moneyfarm/core/Datamanager;", "", "context", "Landroid/content/Context;", "clientManager", "Lcom/moneyfarm/data/network/client/MfClientManager;", "refreshTokenRepository", "Lcom/moneyfarm/data/network/client/RefreshTokenRepository;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "platformManager", "Lcom/moneyfarm/data/preferences/PlatformManager;", "pinManager", "Lcom/moneyfarm/data/preferences/PinManager;", "enrollmentManager", "Lcom/moneyfarm/data/preferences/EnrollmentManager;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "<init>", "(Landroid/content/Context;Lcom/moneyfarm/data/network/client/MfClientManager;Lcom/moneyfarm/data/network/client/RefreshTokenRepository;Lcom/moneyfarm/core/utils/PreferencesManager;Lcom/moneyfarm/data/preferences/PlatformManager;Lcom/moneyfarm/data/preferences/PinManager;Lcom/moneyfarm/data/preferences/EnrollmentManager;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/ds/delegators/AppRouter;)V", "clientManager$1", "refreshTokenRepository$1", "preferencesManager$1", "getUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "userDataSource$1", "nationalitiesMap", "", "", "Lcom/moneyfarm/data/legacy/Nationality;", "nationalities", "Lkotlin/Pair;", "", "taxResidenciesMap", "Lcom/moneyfarm/data/legacy/TaxCountry;", "taxResidencies", "patchCuratedContent", "", "activity", "Landroid/app/Activity;", "uuid", SentryLogEvent.JsonKeys.BODY, "", "callback", "Lcom/moneyfarm/data/network/client/MfClientManager$MFCallback;", "restart", "storePlatformKey", "platformKey", "getPlatform", "Lcom/moneyfarm/data/enum/Platform;", "getPlatformEntity", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "forcePlatform", "platform", "resetPassword", "Lcom/moneyfarm/data/utils/ApiResult;", "email", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCountries", "Lcom/moneyfarm/data/legacy/Country;", "getAccessToken", "getAccessTokenPayload", "getAccessTokenExpireAt", "", "()Ljava/lang/Long;", "clearReferralCode", "getConfig", "Lcom/moneyfarm/data/legacy/Config;", "getSmithersStrings", "variant", "locale", "getLegacyDocuments", "Lcom/moneyfarm/data/legacy/Document;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDocumentFile", "url", "Lokhttp3/ResponseBody;", "getDocumentFileById", "id", "getInvoiceFile", "invoiceId", "getChargedDiscrepancyFile", "discrepancyId", "getCuratedContents", "Lcom/moneyfarm/data/legacy/InAppCuratedContent;", FirebaseAnalytics.Event.LOGIN, "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "password", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginForEnrollment", "signUp", "reCaptchaToken", "firstName", IConstantsKt.ACCEPTED_MARKETING, "", "referralCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pinLogin", "refreshToken", "suspendableRefreshToken", "explicitLogout", "softLogout", "internalLogout", "deleteEnrollmentData", "deleteRefreshToken", "deleteLoggedEmail", "clearInbox", "forgetMe", "deleteLocalEnrollment", "videoCallParams", "Lcom/moneyfarm/data/publicApi/VideoCallParams;", "getActivities", "Lcom/moneyfarm/data/publicApi/Activities;", MessageType.PAGE, "", "pageSize", "fromDate", "cashFlowMetadataType", "", "Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$Type;", "(IILjava/lang/String;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppPreferences", "Lcom/moneyfarm/data/publicApi/AppPreferences;", "updateAppPreferences", Message.JsonKeys.PARAMS, "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginWithOtp", "mfaToken", "otp", "updateUser", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mfaLogin", "recoveryCode", "otpCode", "oobCode", "bindingCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ClientData.KEY_CHALLENGE, "Lcom/moneyfarm/data/network/model/Auth0Challenge;", "challengeType", "authenticatorId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMFAAuthenticators", "enrollmentId", "generateNewToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMFAEnrollmentQRCode", "Lcom/moneyfarm/data/network/model/Auth0Associate;", "confirmedPassword", "getMFAEnrollmentSMS", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "requestTokenForOTPRequest", "initializePlatform", "getUser", "Lcom/moneyfarm/data/publicApi/user/User;", "storeLoggedInEmail", "portfolioIdToGoalId", "Lcom/moneyfarm/data/legacy/PortfolioIdToGoalId;", "portfolioSuggestionRules", "Larrow/core/Either;", "Lcom/moneyfarm/data/network/model/MfError;", "product", "putDeviceToken", "fcmToken", "deviceID", "deleteDeviceToken", "getMFAEnrollments", "Lcom/moneyfarm/data/publicApi/AuthEnrollment;", "getPaymentOrders", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;", "status", "", "([Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelPaymentOrder", "paymentId", "confirmPaymentOrder", "Lcom/moneyfarm/data/publicApi/payment/ConfirmPaymentOrderRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/payment/ConfirmPaymentOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPaymentsCoordinates", "Lcom/moneyfarm/data/publicApi/PayeeDetails;", "productId", "createPaymentReference", "Lcom/moneyfarm/data/publicApi/PaymentReferenceResponse;", "Lcom/moneyfarm/data/publicApi/PaymentReferenceRequest;", "(Lcom/moneyfarm/data/publicApi/PaymentReferenceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPipSignatureDocumentUrl", "Lcom/moneyfarm/data/legacy/PipContract;", "getPipSignatureDocumentState", "Lcom/moneyfarm/data/legacy/PipApplication;", "getAssetAllocation", "Lcom/moneyfarm/data/legacy/AssetAllocation;", "getAddressesForPostCode", "postcode", "Lcom/moneyfarm/data/legacy/Address$AddressList;", "cityLookup", Geo.JsonKeys.CITY, "Lcom/moneyfarm/data/legacy/CityLookup;", "fetchNationalities", "Lcom/moneyfarm/data/legacy/Nationality$Response;", "getNationalitiesMap", "getNationalities", "clearNationalities", "fetchTaxResidencies", "Lcom/moneyfarm/data/legacy/TaxCountry$Response;", "getTaxResidenciesMap", "getTaxResidencies", "clearTaxResidencies", "showInAppUpdatePrompt", "setInAppUpdatePrompted", "getDaysFromLastReview", "setLastPromptReview", "canAskForReview", "canShowGenericBanner", "bannerKey", "Lcom/moneyfarm/core/utils/GenericBannerKey;", "setGenericBannerDismissed", "enrichWizardParams", "getWizardFlows", "Lcom/moneyfarm/data/legacy/Wizard;", "wizard", "Lcom/moneyfarm/data/legacy/Wizard$Type;", "queryParams", "(Landroid/app/Activity;Lcom/moneyfarm/data/legacy/Wizard$Type;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWizardStep", "Lcom/moneyfarm/data/legacy/WizardStep;", "flowId", AddPensionActivity.STEP_ID, "(Landroid/app/Activity;Lcom/moneyfarm/data/legacy/Wizard$Type;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStaticFees", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "getModelPortfolioBreakdown", "Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity;", "genericGET", "headers", "(Landroid/app/Activity;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "genericPOST", "(Landroid/app/Activity;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "genericDELETE", "genericPATCH", "genericPUT", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class Datamanager {
    private static AppRouter appRouter;
    private static MfClientManager clientManager;
    private static Pair<Country, ? extends List<Country>> countries;
    private static Map<String, Country> countriesMap;
    private static EnrollmentManager enrollmentManager;
    private static PinManager pinManager;
    private static PlatformManager platformManager;
    public static PreferencesManager preferencesManager;
    private static String referralCode;
    private static RefreshTokenRepository refreshTokenRepository;
    private static UserDataSource userDataSource;

    /* renamed from: clientManager$1, reason: from kotlin metadata */
    private final MfClientManager clientManager;
    private final Context context;
    private Pair<Nationality, ? extends List<Nationality>> nationalities;
    private Map<String, Nationality> nationalitiesMap;

    /* renamed from: preferencesManager$1, reason: from kotlin metadata */
    private final PreferencesManager preferencesManager;

    /* renamed from: refreshTokenRepository$1, reason: from kotlin metadata */
    private final RefreshTokenRepository refreshTokenRepository;
    private Pair<TaxCountry, ? extends List<TaxCountry>> taxResidencies;
    private Map<String, TaxCountry> taxResidenciesMap;

    /* renamed from: userDataSource$1, reason: from kotlin metadata */
    private final UserDataSource userDataSource;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public Datamanager(Context context, MfClientManager clientManager2, RefreshTokenRepository refreshTokenRepository2, PreferencesManager preferencesManager2, PlatformManager platformManager2, PinManager pinManager2, EnrollmentManager enrollmentManager2, UserDataSource userDataSource2, AppRouter appRouter2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientManager2, "clientManager");
        Intrinsics.checkNotNullParameter(refreshTokenRepository2, "refreshTokenRepository");
        Intrinsics.checkNotNullParameter(preferencesManager2, "preferencesManager");
        Intrinsics.checkNotNullParameter(platformManager2, "platformManager");
        Intrinsics.checkNotNullParameter(pinManager2, "pinManager");
        Intrinsics.checkNotNullParameter(enrollmentManager2, "enrollmentManager");
        Intrinsics.checkNotNullParameter(userDataSource2, "userDataSource");
        Intrinsics.checkNotNullParameter(appRouter2, "appRouter");
        this.context = context;
        this.clientManager = clientManager2;
        this.refreshTokenRepository = refreshTokenRepository2;
        this.preferencesManager = preferencesManager2;
        this.userDataSource = userDataSource2;
        Companion companion = INSTANCE;
        clientManager = clientManager2;
        refreshTokenRepository = refreshTokenRepository2;
        companion.setPreferencesManager(preferencesManager2);
        userDataSource = userDataSource2;
        appRouter = appRouter2;
        pinManager = pinManager2;
        enrollmentManager = enrollmentManager2;
        platformManager = platformManager2;
    }

    public final UserDataSource getUserDataSource() {
        return this.userDataSource;
    }

    /* compiled from: Datamanager.kt */
    @Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0012\u0010\u001d\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J8\u0010 \u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\u001e\u0010%\u001a\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'\u0018\u00010&J&\u0010(\u001a\u00020\u001a2\u001e\u0010%\u001a\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'\u0018\u00010&J\b\u0010)\u001a\u0004\u0018\u00010$J\b\u0010*\u001a\u00020\u001aH\u0002J\u0006\u0010+\u001a\u00020$J\u0010\u0010,\u001a\u00020\u001a2\b\u0010-\u001a\u0004\u0018\u00010$J\u0006\u0010.\u001a\u00020\u001aJ\u0010\u0010.\u001a\u00020\u001a2\u0006\u0010/\u001a\u000200H\u0002J\u0006\u00101\u001a\u000200J\u0006\u00102\u001a\u000203J\u000e\u00104\u001a\u00020\u001a2\u0006\u00105\u001a\u000203J\u000e\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u000200J\u0006\u00108\u001a\u00020\u001aJ\u0006\u00109\u001a\u000200J\n\u0010:\u001a\u0004\u0018\u00010$H\u0002J\b\u0010;\u001a\u00020\u001aH\u0002J\u0006\u0010A\u001a\u00020BJ\u0006\u0010C\u001a\u00020DJ\u001c\u0010E\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020=0'2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\"\u0010F\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010=\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0@0?2\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010G\u001a\u00020\u001aH\u0002J\u000e\u0010I\u001a\u00020\u001a2\u0006\u0010H\u001a\u00020$J\b\u0010J\u001a\u0004\u0018\u00010$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0000\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010<\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020=\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010>\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010=\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0@\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/moneyfarm/core/Datamanager$Companion;", "", "<init>", "()V", "clientManager", "Lcom/moneyfarm/data/network/client/MfClientManager;", "refreshTokenRepository", "Lcom/moneyfarm/data/network/client/RefreshTokenRepository;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "getPreferencesManager$annotations", "getPreferencesManager", "()Lcom/moneyfarm/core/utils/PreferencesManager;", "setPreferencesManager", "(Lcom/moneyfarm/core/utils/PreferencesManager;)V", "pinManager", "Lcom/moneyfarm/data/preferences/PinManager;", "enrollmentManager", "Lcom/moneyfarm/data/preferences/EnrollmentManager;", "platformManager", "Lcom/moneyfarm/data/preferences/PlatformManager;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "setHeaders", "", "request", "Landroid/app/DownloadManager$Request;", "userLogin", "context", "Landroid/content/Context;", "postKycSdkToken", "activity", "Landroid/app/Activity;", "applicationId", "", "callback", "Lcom/moneyfarm/data/network/client/MfClientManager$MFCallback;", "", "getUserNotificationsReference", "getLoggedInEmail", "removeLoggedInEmail", "getPin", "storePin", PinManager.SH_PREF_PIN, "removePin", "clearPasscodeAlert", "", "usePin", "getPinDelay", "", "setPinDelay", "delay", "storeUseFingerprint", "use", "removeUseFingerprint", "useFingerprint", "getPlatformKey", "removePlatformKey", "countriesMap", "Lcom/moneyfarm/data/legacy/Country;", "countries", "Lkotlin/Pair;", "", "getLocale", "Ljava/util/Locale;", "getPlatform", "Lcom/moneyfarm/data/enum/Platform;", "getCountriesMap", "getCountries", "clearCountries", "referralCode", "setReferralCode", "getReferralCode", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {

        /* compiled from: Datamanager.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Platform.values().length];
                try {
                    iArr[Platform.IT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Platform.UK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getPreferencesManager$annotations() {
        }

        private Companion() {
        }

        public final PreferencesManager getPreferencesManager() {
            PreferencesManager preferencesManager = Datamanager.preferencesManager;
            if (preferencesManager != null) {
                return preferencesManager;
            }
            Intrinsics.throwUninitializedPropertyAccessException("preferencesManager");
            return null;
        }

        public final void setPreferencesManager(PreferencesManager preferencesManager) {
            Intrinsics.checkNotNullParameter(preferencesManager, "<set-?>");
            Datamanager.preferencesManager = preferencesManager;
        }

        public final void setHeaders(DownloadManager.Request request) {
            Intrinsics.checkNotNullParameter(request, "request");
            MfClientManager mfClientManager = Datamanager.clientManager;
            if (mfClientManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clientManager");
                mfClientManager = null;
            }
            mfClientManager.setHeaders(request);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0046  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void userLogin(Context context) {
            Context context2;
            if (usePin()) {
                PassCodeActivity.INSTANCE.launchInNewTask(context);
            } else {
                String loggedInEmail = getLoggedInEmail();
                if (loggedInEmail == null || loggedInEmail.length() <= 0) {
                    AppRouter appRouter = Datamanager.appRouter;
                    if (appRouter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("appRouter");
                        appRouter = null;
                    }
                    context2 = context;
                    AppRouter.navigateTo$default(appRouter, context2, new AppRoute.RouteToIntro(true), false, 4, null);
                    if (context2 instanceof Activity) {
                        return;
                    }
                    ((Activity) context2).finish();
                    return;
                }
                LoginActivity.INSTANCE.launchInNewTask(context, getLoggedInEmail());
            }
            context2 = context;
            if (context2 instanceof Activity) {
            }
        }

        public final void postKycSdkToken(Activity activity, String applicationId, MfClientManager.MFCallback<? super Map<String, ? extends Object>> callback) {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            MfClientManager mfClientManager = Datamanager.clientManager;
            if (mfClientManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clientManager");
                mfClientManager = null;
            }
            mfClientManager.getClientApiPublic().postKycSdkToken(activity, applicationId, callback);
        }

        public final void getUserNotificationsReference(MfClientManager.MFCallback<? super Map<String, ? extends Object>> callback) {
            MfClientManager mfClientManager = Datamanager.clientManager;
            if (mfClientManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clientManager");
                mfClientManager = null;
            }
            mfClientManager.getClientApiPublic().getUserNotificationsReference(callback);
        }

        public final String getLoggedInEmail() {
            return getPreferencesManager().getLoggedInEmail();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void removeLoggedInEmail() {
            getPreferencesManager().removeLoggedInEmail();
        }

        public final String getPin() {
            PinManager pinManager = Datamanager.pinManager;
            if (pinManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinManager");
                pinManager = null;
            }
            return pinManager.getPin();
        }

        public final void storePin(String pin) {
            PinManager pinManager = Datamanager.pinManager;
            if (pinManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinManager");
                pinManager = null;
            }
            pinManager.storePin(pin);
        }

        public final void removePin() {
            removePin(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void removePin(boolean clearPasscodeAlert) {
            PinManager pinManager = Datamanager.pinManager;
            if (pinManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinManager");
                pinManager = null;
            }
            pinManager.removePin(clearPasscodeAlert);
        }

        public final boolean usePin() {
            return getPin().length() > 0;
        }

        public final long getPinDelay() {
            PinManager pinManager = Datamanager.pinManager;
            if (pinManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinManager");
                pinManager = null;
            }
            return pinManager.getPinDelay();
        }

        public final void setPinDelay(long delay) {
            PinManager pinManager = Datamanager.pinManager;
            if (pinManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinManager");
                pinManager = null;
            }
            pinManager.setPinDelay(delay);
        }

        public final void storeUseFingerprint(boolean use) {
            getPreferencesManager().storeUseFingerprint(use);
        }

        public final void removeUseFingerprint() {
            getPreferencesManager().removeUseFingerprint();
        }

        public final boolean useFingerprint() {
            return getPreferencesManager().useFingerprint();
        }

        private final String getPlatformKey() {
            PlatformManager platformManager = Datamanager.platformManager;
            if (platformManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("platformManager");
                platformManager = null;
            }
            return platformManager.getPlatformKey();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void removePlatformKey() {
            PlatformManager platformManager = Datamanager.platformManager;
            if (platformManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("platformManager");
                platformManager = null;
            }
            platformManager.removePlatformKey();
        }

        public final Locale getLocale() {
            int i = WhenMappings.$EnumSwitchMapping$0[getPlatform().ordinal()];
            if (i == 1) {
                Locale ITALY = Locale.ITALY;
                Intrinsics.checkNotNullExpressionValue(ITALY, "ITALY");
                return ITALY;
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            Locale UK = Locale.UK;
            Intrinsics.checkNotNullExpressionValue(UK, "UK");
            return UK;
        }

        public final Platform getPlatform() {
            PlatformEntity platform;
            Platform mapTo;
            UserDataSource userDataSource = Datamanager.userDataSource;
            Object obj = null;
            if (userDataSource == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userDataSource");
                userDataSource = null;
            }
            UserEntity cachedUserEntity = userDataSource.getCachedUserEntity();
            if (cachedUserEntity != null && (platform = cachedUserEntity.getPlatform()) != null && (mapTo = new PlatformMapper().mapTo(platform)) != null) {
                return mapTo;
            }
            String platformKey = getPlatformKey();
            if (platformKey != null) {
                Iterator<E> it = Platform.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (StringsKt.equals(((Platform) next).getKey(), platformKey, true)) {
                        obj = next;
                        break;
                    }
                }
                Platform platform2 = (Platform) obj;
                if (platform2 != null) {
                    return platform2;
                }
            }
            Locale locale = Locale.getDefault();
            if (Intrinsics.areEqual(locale, Locale.ITALY) || Intrinsics.areEqual(locale, Locale.ITALIAN)) {
                return Platform.IT;
            }
            return Platform.UK;
        }

        private final Map<String, Country> getCountriesMap(Context context) {
            Object m22924constructorimpl;
            if (Datamanager.countriesMap == null) {
                Datamanager.countriesMap = new LinkedHashMap();
                SerializationUtils serializationUtils = SerializationUtils.INSTANCE;
                InputStream openRawResource = context.getResources().openRawResource(R.raw.country_details);
                Intrinsics.checkNotNullExpressionValue(openRawResource, "openRawResource(...)");
                Reader inputStreamReader = new InputStreamReader(openRawResource, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    String readText = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, null);
                    Type type = new TypeToken<Map<String, ? extends List<? extends String>>>() { // from class: com.moneyfarm.core.Datamanager$Companion$getCountriesMap$$inlined$deserializeStreamWithFallback$default$1
                    }.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Json kotlinxJson = serializationUtils.getKotlinxJson();
                        kotlinxJson.getSerializersModule();
                        m22924constructorimpl = Result.m22924constructorimpl(kotlinxJson.decodeFromString(new LinkedHashMapSerializer(StringSerializer.INSTANCE, new ArrayListSerializer(StringSerializer.INSTANCE)), readText));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        m22924constructorimpl = Result.m22924constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable m22927exceptionOrNullimpl = Result.m22927exceptionOrNullimpl(m22924constructorimpl);
                    if (m22927exceptionOrNullimpl != null) {
                        Object fromJson = SerializationUtils.INSTANCE.getGson().fromJson(readText, type);
                        SerializationLoggingUtils serializationLoggingUtils = SerializationLoggingUtils.INSTANCE;
                        SerializationLoggingUtils.Operation operation = SerializationLoggingUtils.Operation.Deserialization;
                        String simpleName = Reflection.getOrCreateKotlinClass(Map.class).getSimpleName();
                        if (simpleName == null) {
                            simpleName = "Unknown";
                        }
                        SerializationLoggingUtils.log$default(serializationLoggingUtils, operation, simpleName, m22927exceptionOrNullimpl, null, fromJson, null, 40, null);
                        m22924constructorimpl = fromJson;
                    }
                    Map map = (Map) m22924constructorimpl;
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        String str = (String) ((Map.Entry) it.next()).getKey();
                        String str2 = "countries." + str;
                        String smithers = MfS.INSTANCE.smithers(str2, new MfSParam[0]);
                        if (!Intrinsics.areEqual(str2, smithers)) {
                            Map map2 = Datamanager.countriesMap;
                            Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, com.moneyfarm.data.legacy.Country>");
                            TypeIntrinsics.asMutableMap(map2).put(str, getReadableAddress.setFlag(new Country(str, smithers, (List) map.get(str)), context));
                        }
                    }
                } finally {
                }
            }
            Map<String, Country> map3 = Datamanager.countriesMap;
            Intrinsics.checkNotNull(map3);
            return map3;
        }

        public final Pair<Country, List<Country>> getCountries(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (Datamanager.countries == null) {
                Map<String, Country> countriesMap = getCountriesMap(context);
                ArrayList arrayList = new ArrayList();
                Country country = null;
                for (Map.Entry<String, Country> entry : countriesMap.entrySet()) {
                    if (Intrinsics.areEqual(entry.getKey(), getPlatform().getKey())) {
                        country = entry.getValue();
                    } else {
                        arrayList.add(entry.getValue());
                    }
                }
                if (arrayList.size() > 1) {
                    CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.moneyfarm.core.Datamanager$Companion$getCountries$$inlined$sortBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(((Country) t).getNormalizedLowercaseName(), ((Country) t2).getNormalizedLowercaseName());
                        }
                    });
                }
                Datamanager.countries = new Pair(country, arrayList);
            }
            Pair<Country, List<Country>> pair = Datamanager.countries;
            Intrinsics.checkNotNull(pair);
            return pair;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void clearCountries() {
            Datamanager.countriesMap = null;
            Datamanager.countries = null;
        }

        public final void setReferralCode(String referralCode) {
            Intrinsics.checkNotNullParameter(referralCode, "referralCode");
            Datamanager.referralCode = referralCode;
        }

        public final String getReferralCode() {
            return Datamanager.referralCode;
        }
    }

    public final void patchCuratedContent(Activity activity, String uuid, Map<String, Object> body, MfClientManager.MFCallback<? super Unit> callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.clientManager.getClient().patchCuratedContent(activity, uuid, body, callback);
    }

    public final void restart() {
        INSTANCE.userLogin(this.context);
    }

    private final void storePlatformKey(String platformKey) {
        PlatformManager platformManager2 = platformManager;
        if (platformManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("platformManager");
            platformManager2 = null;
        }
        platformManager2.storePlatformKey(platformKey);
    }

    public final Platform getPlatform() {
        return INSTANCE.getPlatform();
    }

    public final PlatformEntity getPlatformEntity() {
        return new PlatformMapper().mapFrom(INSTANCE.getPlatform());
    }

    public final void forcePlatform(Platform platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        storePlatformKey(platform.getKey());
        I18n.INSTANCE.init(getReadableAddress.getLocale(platform));
    }

    public final Object resetPassword(String str, Continuation<? super ApiResult<Unit>> continuation) {
        return this.clientManager.resetPassword(str, continuation);
    }

    public final Pair<Country, List<Country>> getCountries() {
        return INSTANCE.getCountries(this.context);
    }

    public final String getAccessToken() {
        return this.clientManager.getAccessToken();
    }

    public final String getAccessTokenPayload() {
        return this.clientManager.getAccessTokenPayload();
    }

    public final Long getAccessTokenExpireAt() {
        return this.clientManager.getAccessTokenExpireAt();
    }

    public final void clearReferralCode() {
        referralCode = null;
    }

    public final void getConfig(MfClientManager.MFCallback<? super Config> callback) {
        this.clientManager.getClient().getConfig(callback);
    }

    public final void getSmithersStrings(Activity activity, String variant, String locale, MfClientManager.MFCallback<? super Map<String, String>> callback) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(locale, "locale");
        this.clientManager.getClient().getSmithersStrings(activity, variant, locale, callback);
    }

    public final Object getLegacyDocuments(Continuation<? super List<Document>> continuation) {
        return this.clientManager.getClient().getDocuments(continuation);
    }

    public final void getDocumentFile(Activity activity, String url, MfClientManager.MFCallback<? super ResponseBody> callback) {
        this.clientManager.getClient().getDocumentFile(activity, url, callback);
    }

    public final void getDocumentFileById(Activity activity, String id, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(id, "id");
        getDocumentFile(activity, "v0/documents/" + id + "/file", callback);
    }

    public final void getInvoiceFile(Activity activity, String invoiceId, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(invoiceId, "invoiceId");
        this.clientManager.getClient().getInvoiceFile(activity, invoiceId, callback);
    }

    public final void getChargedDiscrepancyFile(Activity activity, String discrepancyId, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(discrepancyId, "discrepancyId");
        this.clientManager.getClient().getChargedDiscrepancyFile(activity, discrepancyId, callback);
    }

    public final Object getCuratedContents(Continuation<? super ApiResult<? extends List<InAppCuratedContent>>> continuation) {
        return this.clientManager.getClient().getCuratedContents(continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0069, code lost:
    
        if (r8 == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object login(String str, String str2, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        Datamanager$login$1 datamanager$login$1;
        int i;
        if (continuation instanceof Datamanager$login$1) {
            datamanager$login$1 = (Datamanager$login$1) continuation;
            if ((datamanager$login$1.label & Integer.MIN_VALUE) != 0) {
                datamanager$login$1.label -= Integer.MIN_VALUE;
                Object obj = datamanager$login$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = datamanager$login$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    INSTANCE.clearCountries();
                    storeLoggedInEmail(str);
                    MfClientManager mfClientManager = this.clientManager;
                    datamanager$login$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    datamanager$login$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    datamanager$login$1.label = 1;
                    obj = mfClientManager.login(str, str2, datamanager$login$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    str2 = (String) datamanager$login$1.L$1;
                    str = (String) datamanager$login$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                Datamanager$login$2 datamanager$login$2 = new Datamanager$login$2(this, null);
                datamanager$login$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                datamanager$login$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                datamanager$login$1.label = 2;
                Object tap = ((ApiResult) obj).tap(datamanager$login$2, datamanager$login$1);
                return tap != coroutine_suspended ? coroutine_suspended : tap;
            }
        }
        datamanager$login$1 = new Datamanager$login$1(this, continuation);
        Object obj2 = datamanager$login$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = datamanager$login$1.label;
        if (i != 0) {
        }
        Datamanager$login$2 datamanager$login$22 = new Datamanager$login$2(this, null);
        datamanager$login$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
        datamanager$login$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
        datamanager$login$1.label = 2;
        Object tap2 = ((ApiResult) obj2).tap(datamanager$login$22, datamanager$login$1);
        if (tap2 != coroutine_suspended2) {
        }
    }

    public final Object loginForEnrollment(String str, String str2, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        return this.clientManager.loginForEnrollment(str, str2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0102 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0103 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object signUp(String str, String str2, String str3, String str4, String str5, boolean z, String str6, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        Datamanager$signUp$1 datamanager$signUp$1;
        int i;
        String str7;
        String str8;
        String str9;
        String str10;
        Object obj;
        boolean z2;
        if (continuation instanceof Datamanager$signUp$1) {
            datamanager$signUp$1 = (Datamanager$signUp$1) continuation;
            if ((datamanager$signUp$1.label & Integer.MIN_VALUE) != 0) {
                datamanager$signUp$1.label -= Integer.MIN_VALUE;
                Datamanager$signUp$1 datamanager$signUp$12 = datamanager$signUp$1;
                Object obj2 = datamanager$signUp$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = datamanager$signUp$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    INSTANCE.clearCountries();
                    storeLoggedInEmail(str);
                    MfClientManager mfClientManager = this.clientManager;
                    datamanager$signUp$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    datamanager$signUp$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    datamanager$signUp$12.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                    datamanager$signUp$12.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                    datamanager$signUp$12.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                    datamanager$signUp$12.L$5 = SpillingKt.nullOutSpilledVariable(str6);
                    datamanager$signUp$12.Z$0 = z;
                    datamanager$signUp$12.label = 1;
                    Object signUp = mfClientManager.signUp(str, str2, str3, str4, str5, z, str6, datamanager$signUp$12);
                    if (signUp != coroutine_suspended) {
                        str7 = str3;
                        str8 = str4;
                        str9 = str5;
                        str10 = str6;
                        obj = signUp;
                        z2 = z;
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z3 = datamanager$signUp$12.Z$0;
                    ResultKt.throwOnFailure(obj2);
                    return obj2;
                }
                boolean z4 = datamanager$signUp$12.Z$0;
                String str11 = (String) datamanager$signUp$12.L$5;
                str9 = (String) datamanager$signUp$12.L$4;
                str8 = (String) datamanager$signUp$12.L$3;
                str7 = (String) datamanager$signUp$12.L$2;
                String str12 = (String) datamanager$signUp$12.L$1;
                String str13 = (String) datamanager$signUp$12.L$0;
                ResultKt.throwOnFailure(obj2);
                z2 = z4;
                str = str13;
                obj = obj2;
                str10 = str11;
                str2 = str12;
                Datamanager$signUp$2 datamanager$signUp$2 = new Datamanager$signUp$2(this, null);
                datamanager$signUp$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                datamanager$signUp$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                datamanager$signUp$12.L$2 = SpillingKt.nullOutSpilledVariable(str7);
                datamanager$signUp$12.L$3 = SpillingKt.nullOutSpilledVariable(str8);
                datamanager$signUp$12.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                datamanager$signUp$12.L$5 = SpillingKt.nullOutSpilledVariable(str10);
                datamanager$signUp$12.Z$0 = z2;
                datamanager$signUp$12.label = 2;
                Object tap = ((ApiResult) obj).tap(datamanager$signUp$2, datamanager$signUp$12);
                return tap != coroutine_suspended ? coroutine_suspended : tap;
            }
        }
        datamanager$signUp$1 = new Datamanager$signUp$1(this, continuation);
        Datamanager$signUp$1 datamanager$signUp$122 = datamanager$signUp$1;
        Object obj22 = datamanager$signUp$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = datamanager$signUp$122.label;
        if (i != 0) {
        }
        Datamanager$signUp$2 datamanager$signUp$22 = new Datamanager$signUp$2(this, null);
        datamanager$signUp$122.L$0 = SpillingKt.nullOutSpilledVariable(str);
        datamanager$signUp$122.L$1 = SpillingKt.nullOutSpilledVariable(str2);
        datamanager$signUp$122.L$2 = SpillingKt.nullOutSpilledVariable(str7);
        datamanager$signUp$122.L$3 = SpillingKt.nullOutSpilledVariable(str8);
        datamanager$signUp$122.L$4 = SpillingKt.nullOutSpilledVariable(str9);
        datamanager$signUp$122.L$5 = SpillingKt.nullOutSpilledVariable(str10);
        datamanager$signUp$122.Z$0 = z2;
        datamanager$signUp$122.label = 2;
        Object tap2 = ((ApiResult) obj).tap(datamanager$signUp$22, datamanager$signUp$122);
        if (tap2 != coroutine_suspended2) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        if (r6 == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object pinLogin(Continuation<? super ApiResult<Unit>> continuation) {
        Datamanager$pinLogin$1 datamanager$pinLogin$1;
        int i;
        if (continuation instanceof Datamanager$pinLogin$1) {
            datamanager$pinLogin$1 = (Datamanager$pinLogin$1) continuation;
            if ((datamanager$pinLogin$1.label & Integer.MIN_VALUE) != 0) {
                datamanager$pinLogin$1.label -= Integer.MIN_VALUE;
                Object obj = datamanager$pinLogin$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = datamanager$pinLogin$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    INSTANCE.clearCountries();
                    MfClientManager mfClientManager = this.clientManager;
                    datamanager$pinLogin$1.label = 1;
                    obj = mfClientManager.pinLogin(datamanager$pinLogin$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Datamanager$pinLogin$2 datamanager$pinLogin$2 = new Datamanager$pinLogin$2(this, null);
                datamanager$pinLogin$1.label = 2;
                Object tap = ((ApiResult) obj).tap(datamanager$pinLogin$2, datamanager$pinLogin$1);
                return tap != coroutine_suspended ? coroutine_suspended : tap;
            }
        }
        datamanager$pinLogin$1 = new Datamanager$pinLogin$1(this, continuation);
        Object obj2 = datamanager$pinLogin$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = datamanager$pinLogin$1.label;
        if (i != 0) {
        }
        Datamanager$pinLogin$2 datamanager$pinLogin$22 = new Datamanager$pinLogin$2(this, null);
        datamanager$pinLogin$1.label = 2;
        Object tap2 = ((ApiResult) obj2).tap(datamanager$pinLogin$22, datamanager$pinLogin$1);
        if (tap2 != coroutine_suspended2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object refreshToken(Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        return this.clientManager.refreshToken(continuation);
    }

    public final Object suspendableRefreshToken(Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        return refreshToken(continuation);
    }

    public final void explicitLogout() {
        internalLogout(true, true, true, true);
    }

    public final void softLogout() {
        internalLogout(false, false, false, false);
    }

    private final void internalLogout(boolean deleteEnrollmentData, boolean deleteRefreshToken, boolean deleteLoggedEmail, boolean clearInbox) {
        this.clientManager.logout();
        if (deleteLoggedEmail) {
            INSTANCE.removeLoggedInEmail();
        }
        forgetMe(deleteRefreshToken, deleteEnrollmentData, clearInbox);
        I18n.INSTANCE.init(INSTANCE.getLocale());
    }

    private final void forgetMe(boolean deleteRefreshToken, boolean deleteLocalEnrollment, boolean clearInbox) {
        if (deleteRefreshToken) {
            this.refreshTokenRepository.removeRefreshToken();
        }
        Companion companion = INSTANCE;
        companion.removePin(true);
        companion.removePlatformKey();
        companion.removeUseFingerprint();
        PreferencesManager preferencesManager2 = this.preferencesManager;
        preferencesManager2.removeAskForNotificationsPermissionPreference();
        preferencesManager2.removePortfolioPerformanceType();
        preferencesManager2.setISABannerNotDismissed();
        preferencesManager2.removeDateLatestArticleWatched();
        preferencesManager2.removeRecurringInvestmentCardDismissed();
        preferencesManager2.removePerformanceFeatureAlertDismissed();
        preferencesManager2.removeLegacyPortfolioPerformanceType();
        preferencesManager2.removeStoryHintDismissed();
        preferencesManager2.removeESGBannerCardDismissed();
        preferencesManager2.removeIsaCashBannerDismissed();
        preferencesManager2.removeJisaBannerDismissed();
        preferencesManager2.removeLiquidityPlusBannerDismissed();
        preferencesManager2.removeThematicInvestingBannerDismissed();
        preferencesManager2.removeLifeInsuranceBannerDismissed();
        preferencesManager2.removeShareInvestingBannerDismissed();
        if (deleteLocalEnrollment) {
            EnrollmentManager enrollmentManager2 = enrollmentManager;
            if (enrollmentManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enrollmentManager");
                enrollmentManager2 = null;
            }
            enrollmentManager2.removeEnrollmentData();
        }
        preferencesManager2.removeInAppUpdatePrompt();
        preferencesManager2.removeAppCompatDelegateNightMode();
        preferencesManager2.removeLastMfaDeviceEnrollPrompt();
        preferencesManager2.removeFADInfoShown();
        companion.clearCountries();
        clearNationalities();
        clearTaxResidencies();
        this.userDataSource.clearAll();
        if (clearInbox) {
            MarketingCloudSdk.requestSdk(new MarketingCloudSdk.WhenReadyListener() { // from class: com.moneyfarm.core.Datamanager$$ExternalSyntheticLambda0
                @Override // com.salesforce.marketingcloud.MarketingCloudSdk.WhenReadyListener
                public final void ready(MarketingCloudSdk marketingCloudSdk) {
                    Datamanager.forgetMe$lambda$1(marketingCloudSdk);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void forgetMe$lambda$1(MarketingCloudSdk sdk) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        sdk.getInboxMessageManager().markAllMessagesDeleted();
    }

    public final Object videoCallParams(Continuation<? super ApiResult<VideoCallParams>> continuation) {
        return this.clientManager.getClientApiPublic().videoCallParams(continuation);
    }

    public static /* synthetic */ Object getActivities$default(Datamanager datamanager, int i, int i2, String str, Set set, Continuation continuation, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            set = SetsKt.emptySet();
        }
        return datamanager.getActivities(i, i2, str, set, continuation);
    }

    public final Object getActivities(int i, int i2, String str, Set<? extends Activities.Entry.Metadata.Type> set, Continuation<? super ApiResult<Activities>> continuation) {
        return this.clientManager.getClientApiPublic().getActivities(i, i2, str, set, continuation);
    }

    public final Object getAppPreferences(Continuation<? super ApiResult<AppPreferences>> continuation) {
        return this.clientManager.getClientApiPublic().getAppPreferences(continuation);
    }

    public final Object updateAppPreferences(Map<String, String> map, Continuation<? super ApiResult<AppPreferences>> continuation) {
        return this.clientManager.getClientApiPublic().updateAppPreferences(map, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (r9 == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loginWithOtp(String str, String str2, boolean z, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        Datamanager$loginWithOtp$1 datamanager$loginWithOtp$1;
        int i;
        if (continuation instanceof Datamanager$loginWithOtp$1) {
            datamanager$loginWithOtp$1 = (Datamanager$loginWithOtp$1) continuation;
            if ((datamanager$loginWithOtp$1.label & Integer.MIN_VALUE) != 0) {
                datamanager$loginWithOtp$1.label -= Integer.MIN_VALUE;
                Object obj = datamanager$loginWithOtp$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = datamanager$loginWithOtp$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfClientManager mfClientManager = this.clientManager;
                    datamanager$loginWithOtp$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    datamanager$loginWithOtp$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    datamanager$loginWithOtp$1.Z$0 = z;
                    datamanager$loginWithOtp$1.label = 1;
                    obj = mfClientManager.loginWithOtp(str, str2, datamanager$loginWithOtp$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z2 = datamanager$loginWithOtp$1.Z$0;
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    z = datamanager$loginWithOtp$1.Z$0;
                    str2 = (String) datamanager$loginWithOtp$1.L$1;
                    str = (String) datamanager$loginWithOtp$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                Datamanager$loginWithOtp$2 datamanager$loginWithOtp$2 = new Datamanager$loginWithOtp$2(z, this, null);
                datamanager$loginWithOtp$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                datamanager$loginWithOtp$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                datamanager$loginWithOtp$1.Z$0 = z;
                datamanager$loginWithOtp$1.label = 2;
                Object tap = ((ApiResult) obj).tap(datamanager$loginWithOtp$2, datamanager$loginWithOtp$1);
                return tap != coroutine_suspended ? coroutine_suspended : tap;
            }
        }
        datamanager$loginWithOtp$1 = new Datamanager$loginWithOtp$1(this, continuation);
        Object obj2 = datamanager$loginWithOtp$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = datamanager$loginWithOtp$1.label;
        if (i != 0) {
        }
        Datamanager$loginWithOtp$2 datamanager$loginWithOtp$22 = new Datamanager$loginWithOtp$2(z, this, null);
        datamanager$loginWithOtp$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
        datamanager$loginWithOtp$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
        datamanager$loginWithOtp$1.Z$0 = z;
        datamanager$loginWithOtp$1.label = 2;
        Object tap2 = ((ApiResult) obj2).tap(datamanager$loginWithOtp$22, datamanager$loginWithOtp$1);
        if (tap2 != coroutine_suspended2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00dc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00dd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mfaLogin(String str, String str2, String str3, String str4, String str5, boolean z, Continuation<? super ApiResult<String>> continuation) {
        Datamanager$mfaLogin$1 datamanager$mfaLogin$1;
        int i;
        String str6;
        boolean z2;
        Object obj;
        String str7;
        String str8;
        if (continuation instanceof Datamanager$mfaLogin$1) {
            datamanager$mfaLogin$1 = (Datamanager$mfaLogin$1) continuation;
            if ((datamanager$mfaLogin$1.label & Integer.MIN_VALUE) != 0) {
                datamanager$mfaLogin$1.label -= Integer.MIN_VALUE;
                Datamanager$mfaLogin$1 datamanager$mfaLogin$12 = datamanager$mfaLogin$1;
                Object obj2 = datamanager$mfaLogin$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = datamanager$mfaLogin$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    MfClientManager mfClientManager = this.clientManager;
                    datamanager$mfaLogin$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    datamanager$mfaLogin$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    datamanager$mfaLogin$12.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                    datamanager$mfaLogin$12.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                    datamanager$mfaLogin$12.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                    datamanager$mfaLogin$12.Z$0 = z;
                    datamanager$mfaLogin$12.label = 1;
                    Object mfaLogin = mfClientManager.mfaLogin(str, str2, str3, str4, str5, datamanager$mfaLogin$12);
                    if (mfaLogin != coroutine_suspended) {
                        str6 = str3;
                        z2 = z;
                        obj = mfaLogin;
                        str7 = str4;
                        str8 = str5;
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z3 = datamanager$mfaLogin$12.Z$0;
                    ResultKt.throwOnFailure(obj2);
                    return obj2;
                }
                boolean z4 = datamanager$mfaLogin$12.Z$0;
                String str9 = (String) datamanager$mfaLogin$12.L$4;
                str7 = (String) datamanager$mfaLogin$12.L$3;
                str6 = (String) datamanager$mfaLogin$12.L$2;
                String str10 = (String) datamanager$mfaLogin$12.L$1;
                String str11 = (String) datamanager$mfaLogin$12.L$0;
                ResultKt.throwOnFailure(obj2);
                z2 = z4;
                str = str11;
                obj = obj2;
                str8 = str9;
                str2 = str10;
                Datamanager$mfaLogin$2 datamanager$mfaLogin$2 = new Datamanager$mfaLogin$2(z2, this, null);
                datamanager$mfaLogin$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                datamanager$mfaLogin$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                datamanager$mfaLogin$12.L$2 = SpillingKt.nullOutSpilledVariable(str6);
                datamanager$mfaLogin$12.L$3 = SpillingKt.nullOutSpilledVariable(str7);
                datamanager$mfaLogin$12.L$4 = SpillingKt.nullOutSpilledVariable(str8);
                datamanager$mfaLogin$12.Z$0 = z2;
                datamanager$mfaLogin$12.label = 2;
                Object tap = ((ApiResult) obj).tap(datamanager$mfaLogin$2, datamanager$mfaLogin$12);
                return tap != coroutine_suspended ? coroutine_suspended : tap;
            }
        }
        datamanager$mfaLogin$1 = new Datamanager$mfaLogin$1(this, continuation);
        Datamanager$mfaLogin$1 datamanager$mfaLogin$122 = datamanager$mfaLogin$1;
        Object obj22 = datamanager$mfaLogin$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = datamanager$mfaLogin$122.label;
        if (i != 0) {
        }
        Datamanager$mfaLogin$2 datamanager$mfaLogin$22 = new Datamanager$mfaLogin$2(z2, this, null);
        datamanager$mfaLogin$122.L$0 = SpillingKt.nullOutSpilledVariable(str);
        datamanager$mfaLogin$122.L$1 = SpillingKt.nullOutSpilledVariable(str2);
        datamanager$mfaLogin$122.L$2 = SpillingKt.nullOutSpilledVariable(str6);
        datamanager$mfaLogin$122.L$3 = SpillingKt.nullOutSpilledVariable(str7);
        datamanager$mfaLogin$122.L$4 = SpillingKt.nullOutSpilledVariable(str8);
        datamanager$mfaLogin$122.Z$0 = z2;
        datamanager$mfaLogin$122.label = 2;
        Object tap2 = ((ApiResult) obj).tap(datamanager$mfaLogin$22, datamanager$mfaLogin$122);
        if (tap2 != coroutine_suspended2) {
        }
    }

    public final Object challenge(String str, String str2, String str3, Continuation<? super ApiResult<Auth0Challenge>> continuation) {
        return this.clientManager.challenge(str, str2, str3, continuation);
    }

    public static /* synthetic */ Object deleteMFAAuthenticators$default(Datamanager datamanager, String str, String str2, String str3, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        String str4 = str3;
        if ((i & 8) != 0) {
            z = true;
        }
        return datamanager.deleteMFAAuthenticators(str, str2, str4, z, continuation);
    }

    public final Object deleteMFAAuthenticators(String str, String str2, String str3, boolean z, Continuation<? super ApiResult<Unit>> continuation) {
        return this.clientManager.deleteMFAAuthenticators(str, str2, str3, z, continuation);
    }

    public final Object getMFAEnrollmentQRCode(String str, String str2, Continuation<? super Pair<Pair<String, String>, Auth0Associate>> continuation) throws Exception {
        return this.clientManager.getMFAEnrollmentQRCode(str, str2, continuation);
    }

    public final Object getMFAEnrollmentSMS(String str, String str2, String str3, Continuation<? super Pair<Pair<String, String>, Auth0Associate>> continuation) throws Exception {
        return this.clientManager.getMFAEnrollmentSMS(str, str2, str3, continuation);
    }

    public final Object requestTokenForOTPRequest(String str, String str2, Continuation<? super ApiResult<Unit>> continuation) {
        MfClientManager mfClientManager = this.clientManager;
        if (str == null) {
            str = "";
        }
        return mfClientManager.requestTokenForOTPRequest(str, str2, continuation);
    }

    public final void initializePlatform(PlatformEntity platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        storePlatformKey(platform.name());
        I18n.INSTANCE.init(INSTANCE.getLocale());
    }

    public final Object getUser(Continuation<? super User> continuation) {
        return this.clientManager.getUser(continuation);
    }

    private final void storeLoggedInEmail(String email) {
        if (!Intrinsics.areEqual(email, INSTANCE.getLoggedInEmail())) {
            forgetMe(false, true, true);
        }
        this.preferencesManager.storeLoggedInEmail(email);
    }

    public final Object portfolioIdToGoalId(Continuation<? super ApiResult<? extends List<PortfolioIdToGoalId>>> continuation) {
        return this.clientManager.getClient().portfolioIdToGoalId(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object portfolioSuggestionRules(String str, Continuation<? super Either<MfError, ? extends Map<String, ? extends Object>>> continuation) {
        Datamanager$portfolioSuggestionRules$1 datamanager$portfolioSuggestionRules$1;
        int i;
        ApiResult apiResult;
        if (continuation instanceof Datamanager$portfolioSuggestionRules$1) {
            datamanager$portfolioSuggestionRules$1 = (Datamanager$portfolioSuggestionRules$1) continuation;
            if ((datamanager$portfolioSuggestionRules$1.label & Integer.MIN_VALUE) != 0) {
                datamanager$portfolioSuggestionRules$1.label -= Integer.MIN_VALUE;
                Object obj = datamanager$portfolioSuggestionRules$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = datamanager$portfolioSuggestionRules$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfClient client = this.clientManager.getClient();
                    datamanager$portfolioSuggestionRules$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    datamanager$portfolioSuggestionRules$1.label = 1;
                    obj = client.portfolioSuggestionRulesLegacy(str, datamanager$portfolioSuggestionRules$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                apiResult = (ApiResult) obj;
                if (apiResult instanceof ApiResult.Error) {
                    if (apiResult instanceof ApiResult.Success) {
                        return new Either.Right(((ApiResult.Success) apiResult).getValue());
                    }
                    throw new NoWhenBranchMatchedException();
                }
                MfError mfError = ((ApiResult.Error) apiResult).getMfError();
                if (mfError == null) {
                    mfError = MfError.INSTANCE.get();
                }
                return new Either.Left(mfError);
            }
        }
        datamanager$portfolioSuggestionRules$1 = new Datamanager$portfolioSuggestionRules$1(this, continuation);
        Object obj2 = datamanager$portfolioSuggestionRules$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = datamanager$portfolioSuggestionRules$1.label;
        if (i != 0) {
        }
        apiResult = (ApiResult) obj2;
        if (apiResult instanceof ApiResult.Error) {
        }
    }

    public final Object putDeviceToken(String str, String str2, Continuation<? super ApiResult<Unit>> continuation) {
        return this.clientManager.getClientApiPublic().updatePushToken(str2, str, continuation);
    }

    public final Object deleteDeviceToken(String str, Continuation<? super ApiResult<Unit>> continuation) {
        return this.clientManager.getClientApiPublic().deletePushToken(str, continuation);
    }

    public final Object getMFAEnrollments(Continuation<? super ApiResult<? extends List<AuthEnrollment>>> continuation) {
        return this.clientManager.getClientApiPublic().getMFAEnrollments(continuation);
    }

    public static /* synthetic */ Object getPaymentOrders$default(Datamanager datamanager, String[] strArr, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            strArr = null;
        }
        return datamanager.getPaymentOrders(strArr, continuation);
    }

    public final Object getPaymentOrders(String[] strArr, Continuation<? super ApiResult<? extends List<PaymentOrder>>> continuation) {
        return this.clientManager.getClientApiPublic().getPaymentOrders(strArr, continuation);
    }

    public final Object cancelPaymentOrder(String str, Continuation<? super ApiResult<PaymentOrder>> continuation) {
        return this.clientManager.getClientApiPublic().cancelPaymentOrder(str, continuation);
    }

    public final Object confirmPaymentOrder(String str, ConfirmPaymentOrderRequest confirmPaymentOrderRequest, Continuation<? super ApiResult<PaymentOrder>> continuation) {
        return this.clientManager.getClientApiPublic().confirmPaymentOrder(str, confirmPaymentOrderRequest, continuation);
    }

    public static /* synthetic */ Object getPaymentsCoordinates$default(Datamanager datamanager, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return datamanager.getPaymentsCoordinates(str, continuation);
    }

    public final Object getPaymentsCoordinates(String str, Continuation<? super ApiResult<PayeeDetails>> continuation) {
        return this.clientManager.getClientApiPublic().getPaymentsCoordinates(str, continuation);
    }

    public final Object createPaymentReference(PaymentReferenceRequest paymentReferenceRequest, Continuation<? super ApiResult<PaymentReferenceResponse>> continuation) {
        return this.clientManager.getClientApiPublic().createPaymentReference(paymentReferenceRequest, continuation);
    }

    public final Object getPipSignatureDocumentUrl(Continuation<? super ApiResult<PipContract>> continuation) {
        return this.clientManager.getClient().getPipSignatureDocumentUrl(continuation);
    }

    public final Object getPipSignatureDocumentState(Continuation<? super ApiResult<PipApplication>> continuation) {
        return this.clientManager.getClient().getPipSignatureDocumentState(continuation);
    }

    public final Object getAssetAllocation(String str, Continuation<? super ApiResult<AssetAllocation>> continuation) {
        return this.clientManager.getClient().getAssetAllocation(str, continuation);
    }

    public final void getAddressesForPostCode(Activity activity, String postcode, MfClientManager.MFCallback<? super Address.AddressList> callback) {
        this.clientManager.getClient().getAddressesForPostCode(activity, postcode, callback);
    }

    public final void cityLookup(Activity activity, String city, MfClientManager.MFCallback<? super List<CityLookup>> callback) {
        this.clientManager.getClient().cityLookup(activity, city, callback);
    }

    private final void fetchNationalities(Activity activity, MfClientManager.MFCallback<? super Nationality.Response> callback) {
        this.clientManager.getClient().getNationalities(activity, callback);
    }

    private final void getNationalitiesMap(Activity activity, final MfClientManager.MFCallback<? super Map<String, Nationality>> callback) {
        if (this.nationalitiesMap == null) {
            fetchNationalities(activity, new MfClientManager.MFCallback<Nationality.Response>() { // from class: com.moneyfarm.core.Datamanager$getNationalitiesMap$1
                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public void onResponse(Nationality.Response response) {
                    Map<String, Nationality> map;
                    Map map2;
                    if ((response != null ? response.getNationalities() : null) != null) {
                        Datamanager.this.nationalitiesMap = new LinkedHashMap();
                        Nationality[] nationalities = response.getNationalities();
                        Intrinsics.checkNotNull(nationalities);
                        for (Nationality nationality : nationalities) {
                            if (nationality.getIso() != null) {
                                getReadableAddress.setLabel(nationality);
                                map2 = Datamanager.this.nationalitiesMap;
                                Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, com.moneyfarm.data.legacy.Nationality>");
                                Map asMutableMap = TypeIntrinsics.asMutableMap(map2);
                                String iso = nationality.getIso();
                                Intrinsics.checkNotNull(iso);
                                asMutableMap.put(iso, nationality);
                            }
                        }
                        MfClientManager.MFCallback<Map<String, Nationality>> mFCallback = callback;
                        map = Datamanager.this.nationalitiesMap;
                        mFCallback.onResponse(map);
                        return;
                    }
                    onFailure(MfError.INSTANCE.get());
                }

                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public void onFailure(MfError error) {
                    callback.onFailure(error);
                }
            });
        }
    }

    public final void getNationalities(Activity activity, final MfClientManager.MFCallback<? super Pair<Nationality, ? extends List<Nationality>>> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Pair<Nationality, ? extends List<Nationality>> pair = this.nationalities;
        if (pair == null) {
            getNationalitiesMap(activity, new MfClientManager.MFCallback<Map<String, ? extends Nationality>>() { // from class: com.moneyfarm.core.Datamanager$getNationalities$1
                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public /* bridge */ /* synthetic */ void onResponse(Map<String, ? extends Nationality> map) {
                    onResponse2((Map<String, Nationality>) map);
                }

                /* renamed from: onResponse, reason: avoid collision after fix types in other method */
                public void onResponse2(Map<String, Nationality> response) {
                    Pair<Nationality, ? extends List<Nationality>> pair2;
                    if (response == null) {
                        onFailure(MfError.INSTANCE.get());
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    Nationality nationality = null;
                    for (Map.Entry<String, Nationality> entry : response.entrySet()) {
                        if (Intrinsics.areEqual(entry.getKey(), Datamanager.this.getPlatform().getKey())) {
                            nationality = entry.getValue();
                        } else {
                            arrayList.add(entry.getValue());
                        }
                    }
                    if (arrayList.size() > 1) {
                        CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.moneyfarm.core.Datamanager$getNationalities$1$onResponse$$inlined$sortBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return ComparisonsKt.compareValues(getReadableAddress.normalizedLowercaseLabel((Nationality) t), getReadableAddress.normalizedLowercaseLabel((Nationality) t2));
                            }
                        });
                    }
                    Datamanager.this.nationalities = new Pair(nationality, arrayList);
                    MfClientManager.MFCallback<Pair<Nationality, ? extends List<Nationality>>> mFCallback = callback;
                    pair2 = Datamanager.this.nationalities;
                    mFCallback.onResponse(pair2);
                }

                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public void onFailure(MfError error) {
                    callback.onFailure(error);
                }
            });
        } else {
            callback.onResponse(pair);
        }
    }

    private final void clearNationalities() {
        this.nationalitiesMap = null;
        this.nationalities = null;
    }

    private final void fetchTaxResidencies(Activity activity, MfClientManager.MFCallback<? super TaxCountry.Response> callback) {
        this.clientManager.getClient().getTaxResidencies(activity, callback);
    }

    private final void getTaxResidenciesMap(Activity activity, final MfClientManager.MFCallback<? super Map<String, TaxCountry>> callback) {
        if (this.taxResidenciesMap == null) {
            fetchTaxResidencies(activity, new MfClientManager.MFCallback<TaxCountry.Response>() { // from class: com.moneyfarm.core.Datamanager$getTaxResidenciesMap$1
                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public void onResponse(TaxCountry.Response response) {
                    Map<String, TaxCountry> map;
                    Map map2;
                    if ((response != null ? response.getTaxResidencies() : null) != null) {
                        Datamanager.this.taxResidenciesMap = new LinkedHashMap();
                        List<TaxCountry> taxResidencies = response.getTaxResidencies();
                        Intrinsics.checkNotNull(taxResidencies);
                        for (TaxCountry taxCountry : taxResidencies) {
                            if (taxCountry.getCode() != null) {
                                getReadableAddress.setLabel(taxCountry);
                                map2 = Datamanager.this.taxResidenciesMap;
                                Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, com.moneyfarm.data.legacy.TaxCountry>");
                                Map asMutableMap = TypeIntrinsics.asMutableMap(map2);
                                String code = taxCountry.getCode();
                                Intrinsics.checkNotNull(code);
                                asMutableMap.put(code, taxCountry);
                            }
                        }
                        MfClientManager.MFCallback<Map<String, TaxCountry>> mFCallback = callback;
                        map = Datamanager.this.taxResidenciesMap;
                        mFCallback.onResponse(map);
                        return;
                    }
                    onFailure(MfError.INSTANCE.get());
                }

                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public void onFailure(MfError error) {
                    callback.onFailure(error);
                }
            });
        }
    }

    public final void getTaxResidencies(Activity activity, final MfClientManager.MFCallback<? super Pair<TaxCountry, ? extends List<TaxCountry>>> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Pair<TaxCountry, ? extends List<TaxCountry>> pair = this.taxResidencies;
        if (pair == null) {
            getTaxResidenciesMap(activity, new MfClientManager.MFCallback<Map<String, ? extends TaxCountry>>() { // from class: com.moneyfarm.core.Datamanager$getTaxResidencies$1
                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public /* bridge */ /* synthetic */ void onResponse(Map<String, ? extends TaxCountry> map) {
                    onResponse2((Map<String, TaxCountry>) map);
                }

                /* renamed from: onResponse, reason: avoid collision after fix types in other method */
                public void onResponse2(Map<String, TaxCountry> response) {
                    Pair<TaxCountry, ? extends List<TaxCountry>> pair2;
                    Context context;
                    if (response == null) {
                        onFailure(MfError.INSTANCE.get());
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    TaxCountry taxCountry = null;
                    for (Map.Entry<String, TaxCountry> entry : response.entrySet()) {
                        TaxCountry value = entry.getValue();
                        context = Datamanager.this.context;
                        getReadableAddress.setFlag(value, context);
                        if (Intrinsics.areEqual(entry.getKey(), Datamanager.this.getPlatform().getKey())) {
                            taxCountry = entry.getValue();
                        } else {
                            arrayList.add(entry.getValue());
                        }
                    }
                    if (arrayList.size() > 1) {
                        CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.moneyfarm.core.Datamanager$getTaxResidencies$1$onResponse$$inlined$sortBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return ComparisonsKt.compareValues(((TaxCountry) t).getNormalizedLowercaseLabel(), ((TaxCountry) t2).getNormalizedLowercaseLabel());
                            }
                        });
                    }
                    Datamanager.this.taxResidencies = new Pair(taxCountry, arrayList);
                    MfClientManager.MFCallback<Pair<TaxCountry, ? extends List<TaxCountry>>> mFCallback = callback;
                    pair2 = Datamanager.this.taxResidencies;
                    mFCallback.onResponse(pair2);
                }

                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public void onFailure(MfError error) {
                    callback.onFailure(error);
                }
            });
        } else {
            callback.onResponse(pair);
        }
    }

    private final void clearTaxResidencies() {
        this.taxResidenciesMap = null;
        this.taxResidencies = null;
    }

    public final boolean showInAppUpdatePrompt() {
        return this.preferencesManager.showInAppUpdatePrompt();
    }

    public final void setInAppUpdatePrompted() {
        this.preferencesManager.setInAppUpdatePrompted();
    }

    public final int getDaysFromLastReview() {
        return this.preferencesManager.getDaysFromLastReview();
    }

    public final void setLastPromptReview() {
        this.preferencesManager.setLastPromptReview();
    }

    public final boolean canAskForReview() {
        return this.preferencesManager.canAskForReview();
    }

    public final boolean canShowGenericBanner(GenericBannerKey bannerKey) {
        Intrinsics.checkNotNullParameter(bannerKey, "bannerKey");
        return this.preferencesManager.getGenericBannerDismissed(bannerKey) == null;
    }

    public final void setGenericBannerDismissed(GenericBannerKey bannerKey) {
        Intrinsics.checkNotNullParameter(bannerKey, "bannerKey");
        this.preferencesManager.setGenericBannerDismissed(bannerKey, true);
    }

    private final Map<String, String> enrichWizardParams(Map<String, String> params) {
        Map createMapBuilder = MapsKt.createMapBuilder();
        createMapBuilder.putAll(params);
        createMapBuilder.put("app_version", String.valueOf(SplitIOFacility.INSTANCE.getAppVersion()));
        return MapsKt.build(createMapBuilder);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ee A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ef A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getWizardFlows(Activity activity, Wizard.Type type, Map<String, String> map, Continuation<? super ApiResult<Wizard>> continuation) {
        Datamanager$getWizardFlows$1 datamanager$getWizardFlows$1;
        Object coroutine_suspended;
        int i;
        MfClient client;
        Map<String, String> enrichWizardParams;
        Wizard.Type type2;
        int i2;
        String str;
        Activity activity2;
        Object user;
        Activity activity3;
        Wizard.Type type3;
        UserEntity userEntity;
        if (continuation instanceof Datamanager$getWizardFlows$1) {
            datamanager$getWizardFlows$1 = (Datamanager$getWizardFlows$1) continuation;
            if ((datamanager$getWizardFlows$1.label & Integer.MIN_VALUE) != 0) {
                datamanager$getWizardFlows$1.label -= Integer.MIN_VALUE;
                Datamanager$getWizardFlows$1 datamanager$getWizardFlows$12 = datamanager$getWizardFlows$1;
                Object obj = datamanager$getWizardFlows$12.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = datamanager$getWizardFlows$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    client = this.clientManager.getClient();
                    enrichWizardParams = enrichWizardParams(map);
                    if (DevelopmentToolsKt.developerOptionsEnabled() && DevelopmentToolsKt.customWizardEnabled(activity)) {
                        UserDataSource userDataSource2 = this.userDataSource;
                        datamanager$getWizardFlows$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                        datamanager$getWizardFlows$12.L$1 = SpillingKt.nullOutSpilledVariable(type);
                        datamanager$getWizardFlows$12.L$2 = SpillingKt.nullOutSpilledVariable(map);
                        datamanager$getWizardFlows$12.L$3 = client;
                        datamanager$getWizardFlows$12.L$4 = activity;
                        datamanager$getWizardFlows$12.L$5 = type;
                        datamanager$getWizardFlows$12.L$6 = enrichWizardParams;
                        datamanager$getWizardFlows$12.label = 1;
                        user = userDataSource2.getUser(datamanager$getWizardFlows$12);
                        if (user != coroutine_suspended) {
                            activity3 = activity;
                            type3 = type;
                        }
                    }
                    type2 = type;
                    i2 = 2;
                    str = null;
                    activity2 = activity;
                    datamanager$getWizardFlows$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                    datamanager$getWizardFlows$12.L$1 = SpillingKt.nullOutSpilledVariable(type);
                    datamanager$getWizardFlows$12.L$2 = SpillingKt.nullOutSpilledVariable(map);
                    datamanager$getWizardFlows$12.L$3 = null;
                    datamanager$getWizardFlows$12.L$4 = null;
                    datamanager$getWizardFlows$12.L$5 = null;
                    datamanager$getWizardFlows$12.L$6 = null;
                    datamanager$getWizardFlows$12.label = i2;
                    Object wizardFlows = client.getWizardFlows(activity2, type2, enrichWizardParams, str, datamanager$getWizardFlows$12);
                    return wizardFlows == coroutine_suspended ? coroutine_suspended : wizardFlows;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Map<String, String> map2 = (Map) datamanager$getWizardFlows$12.L$6;
                type = (Wizard.Type) datamanager$getWizardFlows$12.L$5;
                Activity activity4 = (Activity) datamanager$getWizardFlows$12.L$4;
                client = (MfClient) datamanager$getWizardFlows$12.L$3;
                Map<String, String> map3 = (Map) datamanager$getWizardFlows$12.L$2;
                type3 = (Wizard.Type) datamanager$getWizardFlows$12.L$1;
                activity3 = (Activity) datamanager$getWizardFlows$12.L$0;
                ResultKt.throwOnFailure(obj);
                enrichWizardParams = map2;
                activity = activity4;
                map = map3;
                user = obj;
                userEntity = (UserEntity) ((Either) user).getOrNull();
                if (userEntity == null) {
                    String externalId = userEntity.getExternalId();
                    activity2 = activity;
                    activity = activity3;
                    i2 = 2;
                    type2 = type;
                    type = type3;
                    str = externalId;
                } else {
                    activity2 = activity;
                    activity = activity3;
                    i2 = 2;
                    type2 = type;
                    type = type3;
                    str = null;
                }
                datamanager$getWizardFlows$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                datamanager$getWizardFlows$12.L$1 = SpillingKt.nullOutSpilledVariable(type);
                datamanager$getWizardFlows$12.L$2 = SpillingKt.nullOutSpilledVariable(map);
                datamanager$getWizardFlows$12.L$3 = null;
                datamanager$getWizardFlows$12.L$4 = null;
                datamanager$getWizardFlows$12.L$5 = null;
                datamanager$getWizardFlows$12.L$6 = null;
                datamanager$getWizardFlows$12.label = i2;
                Object wizardFlows2 = client.getWizardFlows(activity2, type2, enrichWizardParams, str, datamanager$getWizardFlows$12);
                if (wizardFlows2 == coroutine_suspended) {
                }
            }
        }
        datamanager$getWizardFlows$1 = new Datamanager$getWizardFlows$1(this, continuation);
        Datamanager$getWizardFlows$1 datamanager$getWizardFlows$122 = datamanager$getWizardFlows$1;
        Object obj2 = datamanager$getWizardFlows$122.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = datamanager$getWizardFlows$122.label;
        if (i != 0) {
        }
        userEntity = (UserEntity) ((Either) user).getOrNull();
        if (userEntity == null) {
        }
        datamanager$getWizardFlows$122.L$0 = SpillingKt.nullOutSpilledVariable(activity);
        datamanager$getWizardFlows$122.L$1 = SpillingKt.nullOutSpilledVariable(type);
        datamanager$getWizardFlows$122.L$2 = SpillingKt.nullOutSpilledVariable(map);
        datamanager$getWizardFlows$122.L$3 = null;
        datamanager$getWizardFlows$122.L$4 = null;
        datamanager$getWizardFlows$122.L$5 = null;
        datamanager$getWizardFlows$122.L$6 = null;
        datamanager$getWizardFlows$122.label = i2;
        Object wizardFlows22 = client.getWizardFlows(activity2, type2, enrichWizardParams, str, datamanager$getWizardFlows$122);
        if (wizardFlows22 == coroutine_suspended) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0149 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x014a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getWizardStep(Activity activity, Wizard.Type type, String str, String str2, Map<String, String> map, Continuation<? super ApiResult<WizardStep>> continuation) {
        Datamanager$getWizardStep$1 datamanager$getWizardStep$1;
        Object coroutine_suspended;
        int i;
        MfClient client;
        Map<String, String> map2;
        String str3;
        Activity activity2;
        Wizard.Type type2;
        Wizard.Type type3;
        String str4;
        String str5;
        Map<String, String> map3;
        String str6;
        Activity activity3;
        String str7;
        Wizard.Type type4;
        Map<String, String> map4;
        Object obj;
        UserEntity userEntity;
        if (continuation instanceof Datamanager$getWizardStep$1) {
            datamanager$getWizardStep$1 = (Datamanager$getWizardStep$1) continuation;
            if ((datamanager$getWizardStep$1.label & Integer.MIN_VALUE) != 0) {
                datamanager$getWizardStep$1.label -= Integer.MIN_VALUE;
                Datamanager$getWizardStep$1 datamanager$getWizardStep$12 = datamanager$getWizardStep$1;
                Object obj2 = datamanager$getWizardStep$12.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = datamanager$getWizardStep$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    client = this.clientManager.getClient();
                    map2 = map;
                    Map<String, String> enrichWizardParams = enrichWizardParams(map2);
                    if (DevelopmentToolsKt.developerOptionsEnabled() && DevelopmentToolsKt.customWizardEnabled(activity)) {
                        UserDataSource userDataSource2 = this.userDataSource;
                        datamanager$getWizardStep$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                        datamanager$getWizardStep$12.L$1 = SpillingKt.nullOutSpilledVariable(type);
                        datamanager$getWizardStep$12.L$2 = SpillingKt.nullOutSpilledVariable(str);
                        datamanager$getWizardStep$12.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                        datamanager$getWizardStep$12.L$4 = SpillingKt.nullOutSpilledVariable(map2);
                        datamanager$getWizardStep$12.L$5 = client;
                        datamanager$getWizardStep$12.L$6 = activity;
                        type4 = type;
                        datamanager$getWizardStep$12.L$7 = type4;
                        datamanager$getWizardStep$12.L$8 = str;
                        str3 = str2;
                        datamanager$getWizardStep$12.L$9 = str3;
                        datamanager$getWizardStep$12.L$10 = enrichWizardParams;
                        datamanager$getWizardStep$12.label = 1;
                        Object user = userDataSource2.getUser(datamanager$getWizardStep$12);
                        if (user != coroutine_suspended) {
                            map4 = enrichWizardParams;
                            obj = user;
                            activity2 = activity;
                            type3 = type4;
                            str4 = str;
                            str5 = str3;
                            activity3 = activity2;
                            str7 = str4;
                        }
                    }
                    str3 = str2;
                    activity2 = activity;
                    type2 = type;
                    type3 = type2;
                    str4 = str;
                    str5 = str3;
                    map3 = enrichWizardParams;
                    str6 = null;
                    activity3 = activity2;
                    str7 = str4;
                    datamanager$getWizardStep$12.L$0 = SpillingKt.nullOutSpilledVariable(activity2);
                    datamanager$getWizardStep$12.L$1 = SpillingKt.nullOutSpilledVariable(type3);
                    datamanager$getWizardStep$12.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                    datamanager$getWizardStep$12.L$3 = SpillingKt.nullOutSpilledVariable(str5);
                    datamanager$getWizardStep$12.L$4 = SpillingKt.nullOutSpilledVariable(map2);
                    datamanager$getWizardStep$12.L$5 = null;
                    datamanager$getWizardStep$12.L$6 = null;
                    datamanager$getWizardStep$12.L$7 = null;
                    datamanager$getWizardStep$12.L$8 = null;
                    datamanager$getWizardStep$12.L$9 = null;
                    datamanager$getWizardStep$12.L$10 = null;
                    datamanager$getWizardStep$12.label = 2;
                    Object wizardStep = client.getWizardStep(activity3, type2, str7, str3, map3, str6, datamanager$getWizardStep$12);
                    return wizardStep == coroutine_suspended ? coroutine_suspended : wizardStep;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                    return obj2;
                }
                Map<String, String> map5 = (Map) datamanager$getWizardStep$12.L$10;
                String str8 = (String) datamanager$getWizardStep$12.L$9;
                str7 = (String) datamanager$getWizardStep$12.L$8;
                type4 = (Wizard.Type) datamanager$getWizardStep$12.L$7;
                activity3 = (Activity) datamanager$getWizardStep$12.L$6;
                client = (MfClient) datamanager$getWizardStep$12.L$5;
                Map<String, String> map6 = (Map) datamanager$getWizardStep$12.L$4;
                str5 = (String) datamanager$getWizardStep$12.L$3;
                str4 = (String) datamanager$getWizardStep$12.L$2;
                type3 = (Wizard.Type) datamanager$getWizardStep$12.L$1;
                activity2 = (Activity) datamanager$getWizardStep$12.L$0;
                ResultKt.throwOnFailure(obj2);
                obj = obj2;
                map2 = map6;
                str3 = str8;
                map4 = map5;
                userEntity = (UserEntity) ((Either) obj).getOrNull();
                if (userEntity == null) {
                    str6 = userEntity.getExternalId();
                    Wizard.Type type5 = type4;
                    map3 = map4;
                    type2 = type5;
                } else {
                    Wizard.Type type6 = type4;
                    map3 = map4;
                    type2 = type6;
                    str6 = null;
                }
                datamanager$getWizardStep$12.L$0 = SpillingKt.nullOutSpilledVariable(activity2);
                datamanager$getWizardStep$12.L$1 = SpillingKt.nullOutSpilledVariable(type3);
                datamanager$getWizardStep$12.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                datamanager$getWizardStep$12.L$3 = SpillingKt.nullOutSpilledVariable(str5);
                datamanager$getWizardStep$12.L$4 = SpillingKt.nullOutSpilledVariable(map2);
                datamanager$getWizardStep$12.L$5 = null;
                datamanager$getWizardStep$12.L$6 = null;
                datamanager$getWizardStep$12.L$7 = null;
                datamanager$getWizardStep$12.L$8 = null;
                datamanager$getWizardStep$12.L$9 = null;
                datamanager$getWizardStep$12.L$10 = null;
                datamanager$getWizardStep$12.label = 2;
                Object wizardStep2 = client.getWizardStep(activity3, type2, str7, str3, map3, str6, datamanager$getWizardStep$12);
                if (wizardStep2 == coroutine_suspended) {
                }
            }
        }
        datamanager$getWizardStep$1 = new Datamanager$getWizardStep$1(this, continuation);
        Datamanager$getWizardStep$1 datamanager$getWizardStep$122 = datamanager$getWizardStep$1;
        Object obj22 = datamanager$getWizardStep$122.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = datamanager$getWizardStep$122.label;
        if (i != 0) {
        }
        userEntity = (UserEntity) ((Either) obj).getOrNull();
        if (userEntity == null) {
        }
        datamanager$getWizardStep$122.L$0 = SpillingKt.nullOutSpilledVariable(activity2);
        datamanager$getWizardStep$122.L$1 = SpillingKt.nullOutSpilledVariable(type3);
        datamanager$getWizardStep$122.L$2 = SpillingKt.nullOutSpilledVariable(str4);
        datamanager$getWizardStep$122.L$3 = SpillingKt.nullOutSpilledVariable(str5);
        datamanager$getWizardStep$122.L$4 = SpillingKt.nullOutSpilledVariable(map2);
        datamanager$getWizardStep$122.L$5 = null;
        datamanager$getWizardStep$122.L$6 = null;
        datamanager$getWizardStep$122.L$7 = null;
        datamanager$getWizardStep$122.L$8 = null;
        datamanager$getWizardStep$122.L$9 = null;
        datamanager$getWizardStep$122.L$10 = null;
        datamanager$getWizardStep$122.label = 2;
        Object wizardStep22 = client.getWizardStep(activity3, type2, str7, str3, map3, str6, datamanager$getWizardStep$122);
        if (wizardStep22 == coroutine_suspended) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getStaticFees(String str, Continuation<? super Either<? extends MfErrorEntity, StaticFeesEntity>> continuation) {
        Datamanager$getStaticFees$1 datamanager$getStaticFees$1;
        int i;
        StaticFeesMapper staticFeesMapper;
        try {
            if (continuation instanceof Datamanager$getStaticFees$1) {
                datamanager$getStaticFees$1 = (Datamanager$getStaticFees$1) continuation;
                if ((datamanager$getStaticFees$1.label & Integer.MIN_VALUE) != 0) {
                    datamanager$getStaticFees$1.label -= Integer.MIN_VALUE;
                    Object obj = datamanager$getStaticFees$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = datamanager$getStaticFees$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        StaticFeesMapper staticFeesMapper2 = new StaticFeesMapper(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
                        MfClient client = this.clientManager.getClient();
                        datamanager$getStaticFees$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        datamanager$getStaticFees$1.L$1 = staticFeesMapper2;
                        datamanager$getStaticFees$1.label = 1;
                        Object staticFees = client.getStaticFees(str, datamanager$getStaticFees$1);
                        if (staticFees == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = staticFees;
                        staticFeesMapper = staticFeesMapper2;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        staticFeesMapper = (StaticFeesMapper) datamanager$getStaticFees$1.L$1;
                        ResultKt.throwOnFailure(obj);
                    }
                    return EitherKt.right(staticFeesMapper.mapFrom((StaticFeesData) obj));
                }
            }
            if (i != 0) {
            }
            return EitherKt.right(staticFeesMapper.mapFrom((StaticFeesData) obj));
        } catch (Exception unused) {
            return EitherKt.left(MfErrorEntity.EmptyError.INSTANCE);
        }
        datamanager$getStaticFees$1 = new Datamanager$getStaticFees$1(this, continuation);
        Object obj2 = datamanager$getStaticFees$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = datamanager$getStaticFees$1.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getModelPortfolioBreakdown(String str, Continuation<? super Either<? extends MfErrorEntity, ModelPortfolioBreakdownEntity>> continuation) {
        Datamanager$getModelPortfolioBreakdown$1 datamanager$getModelPortfolioBreakdown$1;
        int i;
        try {
            if (continuation instanceof Datamanager$getModelPortfolioBreakdown$1) {
                datamanager$getModelPortfolioBreakdown$1 = (Datamanager$getModelPortfolioBreakdown$1) continuation;
                if ((datamanager$getModelPortfolioBreakdown$1.label & Integer.MIN_VALUE) != 0) {
                    datamanager$getModelPortfolioBreakdown$1.label -= Integer.MIN_VALUE;
                    Object obj = datamanager$getModelPortfolioBreakdown$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = datamanager$getModelPortfolioBreakdown$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        MfClient client = this.clientManager.getClient();
                        datamanager$getModelPortfolioBreakdown$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        datamanager$getModelPortfolioBreakdown$1.label = 1;
                        obj = client.getModelPortfolioBreakdown(str, datamanager$getModelPortfolioBreakdown$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return EitherKt.right(obj);
                }
            }
            if (i != 0) {
            }
            return EitherKt.right(obj);
        } catch (Exception unused) {
            return EitherKt.left(MfErrorEntity.EmptyError.INSTANCE);
        }
        datamanager$getModelPortfolioBreakdown$1 = new Datamanager$getModelPortfolioBreakdown$1(this, continuation);
        Object obj2 = datamanager$getModelPortfolioBreakdown$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = datamanager$getModelPortfolioBreakdown$1.label;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object genericGET$default(Datamanager datamanager, Activity activity, Map map, String str, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        return datamanager.genericGET(activity, (Map<String, String>) map, str, (Continuation<? super ResponseBody>) continuation);
    }

    public static /* synthetic */ Object genericPOST$default(Datamanager datamanager, Activity activity, Map map, String str, Object obj, Continuation continuation, int i, Object obj2) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        return datamanager.genericPOST(activity, (Map<String, String>) map, str, obj, (Continuation<? super ResponseBody>) continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void genericGET$default(Datamanager datamanager, Activity activity, Map map, String str, MfClientManager.MFCallback mFCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        datamanager.genericGET(activity, (Map<String, String>) map, str, (MfClientManager.MFCallback<? super ResponseBody>) mFCallback);
    }

    public final void genericGET(Activity activity, Map<String, String> headers, String url, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.clientManager.getClient().genericGET(activity, headers, url, callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void genericDELETE$default(Datamanager datamanager, Activity activity, Map map, String str, MfClientManager.MFCallback mFCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        datamanager.genericDELETE(activity, map, str, mFCallback);
    }

    public final void genericDELETE(Activity activity, Map<String, String> headers, String url, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.clientManager.getClient().genericDELETE(activity, headers, url, callback);
    }

    public static /* synthetic */ void genericPOST$default(Datamanager datamanager, Activity activity, Map map, String str, Object obj, MfClientManager.MFCallback mFCallback, int i, Object obj2) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        datamanager.genericPOST(activity, (Map<String, String>) map, str, obj, (MfClientManager.MFCallback<? super ResponseBody>) mFCallback);
    }

    public final void genericPOST(Activity activity, Map<String, String> headers, String url, Object body, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.clientManager.getClient().genericPOST(activity, headers, url, body, callback);
    }

    public static /* synthetic */ void genericPATCH$default(Datamanager datamanager, Activity activity, Map map, String str, Object obj, MfClientManager.MFCallback mFCallback, int i, Object obj2) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        datamanager.genericPATCH(activity, map, str, obj, mFCallback);
    }

    public final void genericPATCH(Activity activity, Map<String, String> headers, String url, Object body, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.clientManager.getClient().genericPATCH(activity, headers, url, body, callback);
    }

    public static /* synthetic */ void genericPUT$default(Datamanager datamanager, Activity activity, Map map, String str, Object obj, MfClientManager.MFCallback mFCallback, int i, Object obj2) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        datamanager.genericPUT(activity, map, str, obj, mFCallback);
    }

    public final void genericPUT(Activity activity, Map<String, String> headers, String url, Object body, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.clientManager.getClient().genericPUT(activity, headers, url, body, callback);
    }

    public final Object genericGET(Activity activity, Map<String, String> map, String str, Continuation<? super ResponseBody> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        this.clientManager.getClient().genericGET(activity, map, str, new MfClientManager.MFCallback<ResponseBody>() { // from class: com.moneyfarm.core.Datamanager$genericGET$2$1
            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onResponse(ResponseBody response) {
                CancellableContinuation<ResponseBody> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m22924constructorimpl(response));
            }

            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onFailure(MfError error) {
                CancellableContinuation<ResponseBody> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m22924constructorimpl(ResultKt.createFailure(MfError.INSTANCE.toThrowable(error))));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Object genericPOST(Activity activity, Map<String, String> map, String str, Object obj, Continuation<? super ResponseBody> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        this.clientManager.getClient().genericPOST(activity, map, str, obj, new MfClientManager.MFCallback<ResponseBody>() { // from class: com.moneyfarm.core.Datamanager$genericPOST$2$1
            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onResponse(ResponseBody response) {
                CancellableContinuation<ResponseBody> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m22924constructorimpl(response));
            }

            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onFailure(MfError error) {
                CancellableContinuation<ResponseBody> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m22924constructorimpl(ResultKt.createFailure(MfError.INSTANCE.toThrowable(error))));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
